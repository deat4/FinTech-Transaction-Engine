package com.fintech.account.service.impl;

import com.fintech.account.entity.PaymentChannel;
import com.fintech.account.mapper.PaymentChannelMapper;
import com.fintech.account.service.IPaymentChannelService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 支付渠道配置表 服务实现类
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Service
public class PaymentChannelServiceImpl extends ServiceImpl<PaymentChannelMapper, PaymentChannel> implements IPaymentChannelService {

}
