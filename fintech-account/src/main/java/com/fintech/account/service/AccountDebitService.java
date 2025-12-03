package com.fintech.account.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fintech.account.entity.Account;
import com.fintech.account.mapper.AccountMapper;
import com.fintech.common.exception.BusinessException;
import com.fintech.common.exception.GlobalErrorCode;
import com.fintech.common.response.Result;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource; // Spring Boot 3 使用 jakarta
import java.math.BigDecimal;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class AccountDebitService {

    @Resource
    private AccountMapper accountMapper;

    @Resource
    private RedissonClient redissonClient; // 注入 Redisson

    private static final int MAX_RETRY = 3;
    private static final Random RANDOM = new Random();

    /**
     * 核心扣款逻辑 (带分布式锁 + 乐观锁重试)
     */
    @Transactional(rollbackFor = Exception.class)
    public void debit(String accountNo, BigDecimal amount) {
        // 1. 基础校验
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("扣款金额必须大于0");
        }

        String lockKey = "lock:account:" + accountNo;
        RLock lock = redissonClient.getLock(lockKey);

        int attempt = 0;
        while (attempt < MAX_RETRY) {
            boolean isLocked = false;
            try {
                // 2. 尝试加锁 (等待3秒，持有10秒)
                isLocked = lock.tryLock(3, 10, TimeUnit.SECONDS);

                if (isLocked) {
                    // 3. 查询账户
                    Account account = accountMapper.selectOne(
                            new LambdaQueryWrapper<Account>().eq(Account::getAccountNo, accountNo)
                    );

                    if (account == null)  throw new BusinessException(GlobalErrorCode.ACCOUNT_NOT_EXIST);
                    if (account.getStatus() != 1) throw new BusinessException(GlobalErrorCode.CONCURRENT_UPDATE_ERROR);


                    // 4. 余额校验
                    if (account.getBalance().compareTo(amount) < 0) {
                        throw new BusinessException(GlobalErrorCode.BALANCE_INSUFFICIENT);
                    }

                    // 5. 乐观锁更新 (SQL: update set balance=x, version=v+1 where id=x and version=v)
                    // MyBatisPlus 乐观锁插件需要配置，这里我们可以手动写 SQL 或者利用 MP 的机制
                    // 为了演示原理，我们这里用 MP 的 update 配合 version 条件

                    account.setBalance(account.getBalance().subtract(amount));
                    // 注意：MP 的 updateById 会自动处理 version 字段（如果配置了插件），
                    // 但为了稳妥，我们这里通常建议手写 Mapper XML 或者使用 Wrapper 显式控制

                    int rows = accountMapper.update(null,
                            new com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<Account>()
                                    .set(Account::getBalance, account.getBalance()) // 更新余额
                                    .set(Account::getVersion, account.getVersion() + 1) // 版本+1
                                    .eq(Account::getId, account.getId())
                                    .eq(Account::getVersion, account.getVersion()) // 旧版本号匹配
                                    .ge(Account::getBalance, BigDecimal.ZERO) // 数据库层面双重兜底
                    );

                    if (rows == 1) {
                        log.info("扣款成功: account={}, amount={}", accountNo, amount);
                        return; // ✅ 成功
                    }
                    // 更新失败（rows=0），说明Version变了，进入重试
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("系统繁忙");
            } finally {
                if (isLocked) lock.unlock();
            }

            // 6. 重试退避
            attempt++;
            try {
                Thread.sleep(50 + RANDOM.nextInt(50));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        throw new RuntimeException("系统繁忙，请稍后重试(Optimistic Lock)");
    }
}