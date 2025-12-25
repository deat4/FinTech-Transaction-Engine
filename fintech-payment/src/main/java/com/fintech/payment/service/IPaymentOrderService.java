package com.fintech.payment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fintech.payment.entity.PaymentOrder;
import java.math.BigDecimal;

public interface IPaymentOrderService extends IService<PaymentOrder> {

    /**
     * 创建支付订单 (核心业务)
     *
     * @param userId 用户ID
     * @param amount 金额
     * @return 创建好的订单实体
     */
    PaymentOrder createOrder(String userId, BigDecimal amount);

    public String pay(String orderNo);
    /**
     * 处理渠道回调 (模拟)
     * @param orderNo 订单号
     * @return 处理结果
     */
    String processCallback(String orderNo);
}