package com.fintech.payment.service.impl;

import com.fintech.payment.entity.PaymentChannel;
import com.fintech.payment.mapper.PaymentChannelMapper;
import com.fintech.payment.service.IPaymentChannelService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 支付渠道配置表 服务实现类
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-25
 */
@Service
public class PaymentChannelServiceImpl extends ServiceImpl<PaymentChannelMapper, PaymentChannel> implements IPaymentChannelService {

}
