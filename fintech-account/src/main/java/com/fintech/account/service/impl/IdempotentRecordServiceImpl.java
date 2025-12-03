package com.fintech.account.service.impl;

import com.fintech.account.entity.IdempotentRecord;
import com.fintech.account.mapper.IdempotentRecordMapper;
import com.fintech.account.service.IIdempotentRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 接口幂等记录表 服务实现类
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Service
public class IdempotentRecordServiceImpl extends ServiceImpl<IdempotentRecordMapper, IdempotentRecord> implements IIdempotentRecordService {

}
