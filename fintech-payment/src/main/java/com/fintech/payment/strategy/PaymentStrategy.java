package com.fintech.payment.strategy;

import com.fintech.payment.entity.PaymentOrder;

public interface PaymentStrategy {

    /**
     * 获取渠道编码 (如: ALIPAY, WECHAT)
     */
    String getChannelCode();

    /**
     * 发起支付
     * @param order 订单信息
     * @return 渠道返回的支付参数 (如支付宝的HTML表单，或微信的预支付ID)
     */
    String pay(PaymentOrder order);
}