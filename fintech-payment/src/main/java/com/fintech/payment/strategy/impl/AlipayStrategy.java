package com.fintech.payment.strategy.impl;

import com.fintech.payment.entity.PaymentOrder;
import com.fintech.payment.strategy.PaymentStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component // 注册为 Spring Bean
public class AlipayStrategy implements PaymentStrategy {

    @Override
    public String getChannelCode() {
        return "ALIPAY";
    }

    @Override
    public String pay(PaymentOrder order) {
        log.info("==> 正在调用 [支付宝] 渠道... 订单号: {}", order.getOrderNo());

        // 模拟：真实场景这里会调用 Alipay SDK
        // 这里暂时返回一个模拟的 HTML 表单或跳转链接
        return "https://openapi.alipaydev.com/gateway.do?mock_params=" + order.getOrderNo();
    }
}