package com.fintech.account.service.impl;

import com.fintech.account.entity.TransactionLog;
import com.fintech.account.mapper.TransactionLogMapper;
import com.fintech.account.service.ITransactionLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 会计分录流水表 服务实现类
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Service
public class TransactionLogServiceImpl extends ServiceImpl<TransactionLogMapper, TransactionLog> implements ITransactionLogService {

}
