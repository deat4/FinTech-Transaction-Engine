package com.fintech.account.service.impl;

import com.fintech.account.entity.FreezeLog;
import com.fintech.account.mapper.FreezeLogMapper;
import com.fintech.account.service.IFreezeLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 资金冻结流水表 服务实现类
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Service
public class FreezeLogServiceImpl extends ServiceImpl<FreezeLogMapper, FreezeLog> implements IFreezeLogService {

}
