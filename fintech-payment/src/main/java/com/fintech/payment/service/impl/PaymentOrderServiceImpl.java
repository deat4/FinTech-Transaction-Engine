package com.fintech.payment.service.impl;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fintech.common.enums.PaymentEvent;
import com.fintech.common.enums.PaymentStatus;
import com.fintech.payment.entity.PaymentOrder;
import com.fintech.payment.fsm.PaymentStateMachine;
import com.fintech.payment.mapper.PaymentOrderMapper;
import com.fintech.payment.service.IPaymentOrderService;
import com.fintech.payment.strategy.PaymentStrategy;
import com.fintech.payment.strategy.PaymentStrategyFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentOrderServiceImpl extends ServiceImpl<PaymentOrderMapper, PaymentOrder> implements IPaymentOrderService {

    private final PaymentStateMachine stateMachine;
    private final PaymentStrategyFactory strategyFactory;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PaymentOrder createOrder(String userId, BigDecimal amount) {

        // 1. 参数基础校验
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("支付金额必须大于0");
        }

        // 2. 构建订单实体
        PaymentOrder order = new PaymentOrder();
        String bizNo = IdUtil.getSnowflakeNextIdStr();
        order.setBizNo(bizNo);
        order.setOrderNo("PAY_" + bizNo);
        order.setUserId(userId);
        order.setAccountNo("TEST_001");
        order.setAmount(amount);
        order.setBizType("TOPUP");
        order.setChannelCode("ALIPAY");

        // 3. 状态机初始化
        order.setStatus((byte) PaymentStatus.INITIAL.getCode());
        order.setExpireTime(LocalDateTime.now().plusMinutes(15));

        // 4. 落库保存
        boolean success = this.save(order);
        if (!success) {
            // ✅ 修正 1: 数据库写入失败属于系统状态异常，非业务逻辑错误
            throw new IllegalStateException("订单创建失败，数据库写入异常");
        }

        log.info("支付订单创建成功: orderNo={}, amount={}, status={}",
                order.getOrderNo(), order.getAmount(), order.getStatus());

        return order;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String pay(String orderNo) {
        // 1. 查询订单
        PaymentOrder order = this.getOne(new LambdaQueryWrapper<PaymentOrder>()
                .eq(PaymentOrder::getOrderNo, orderNo));

        if (order == null) {
            // ✅ 修正 2: 参数(orderNo)查不到数据，属于非法参数
            throw new IllegalArgumentException("订单不存在: " + orderNo);
        }

        // 2. 状态机检查
        PaymentStatus currentStatus = PaymentStatus.getByCode(Integer.valueOf(order.getStatus()));
        PaymentStatus nextStatus = stateMachine.getNextStatus(currentStatus, PaymentEvent.PAY_PROCESS);

        // 3. 更新数据库状态
        order.setStatus((byte) nextStatus.getCode());

        boolean updateSuccess = this.updateById(order);
        if (!updateSuccess) {
            // ✅ 修正 3: 更新失败通常意味着乐观锁冲突或记录被删，属于非法状态
            throw new IllegalStateException("订单状态并发更新失败，请重试");
        }

        // 4. 路由策略
        PaymentStrategy strategy = strategyFactory.getStrategy(order.getChannelCode());

        // 5. 执行渠道动作
        String result = strategy.pay(order);

        log.info("发起支付请求成功，渠道返回: {}", result);
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String processCallback(String orderNo) {
        // 1. 查询订单
        PaymentOrder order = this.getOne(new LambdaQueryWrapper<PaymentOrder>()
                .eq(PaymentOrder::getOrderNo, orderNo));

        if (order == null) {
            // ✅ 修正 4: 同上，查无此单
            throw new IllegalArgumentException("回调订单不存在: " + orderNo);
        }

        // 2. 幂等性检查
        if (order.getStatus() == (byte) com.fintech.common.enums.PaymentStatus.SUCCESS.getCode()) {
            log.warn("收到重复回调，订单已成功. orderNo={}", orderNo);
            return "SUCCESS";
        }

        // 3. 状态机流转
        com.fintech.common.enums.PaymentStatus nextStatus = stateMachine.getNextStatus(
                com.fintech.common.enums.PaymentStatus.getByCode(Integer.valueOf(order.getStatus())),
                com.fintech.common.enums.PaymentEvent.PAY_SUCCESS
        );

        // 4. 更新数据库
        order.setStatus((byte) nextStatus.getCode());
        order.setUpdateTime(LocalDateTime.now());

        boolean updateSuccess = this.updateById(order);
        if (!updateSuccess) {
            // ✅ 修正 5: 严谨起见，这里也加上判断
            throw new IllegalStateException("回调更新状态失败");
        }

        // TODO: 下一阶段在这里发送 RocketMQ 消息通知 Account 服务加积分/发短信

        log.info("订单回调处理成功，状态已更新为 SUCCESS. OrderNo={}", orderNo);

        return "SUCCESS";
    }
}