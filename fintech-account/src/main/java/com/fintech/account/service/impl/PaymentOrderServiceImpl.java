package com.fintech.account.service.impl;

import com.fintech.account.entity.PaymentOrder;
import com.fintech.account.mapper.PaymentOrderMapper;
import com.fintech.account.service.IPaymentOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 支付订单表 服务实现类
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Service
public class PaymentOrderServiceImpl extends ServiceImpl<PaymentOrderMapper, PaymentOrder> implements IPaymentOrderService {

}
