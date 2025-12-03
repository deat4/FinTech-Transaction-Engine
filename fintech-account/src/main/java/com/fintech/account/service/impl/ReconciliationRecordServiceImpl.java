package com.fintech.account.service.impl;

import com.fintech.account.entity.ReconciliationRecord;
import com.fintech.account.mapper.ReconciliationRecordMapper;
import com.fintech.account.service.IReconciliationRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 每日对账记录表 服务实现类
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Service
public class ReconciliationRecordServiceImpl extends ServiceImpl<ReconciliationRecordMapper, ReconciliationRecord> implements IReconciliationRecordService {

}
