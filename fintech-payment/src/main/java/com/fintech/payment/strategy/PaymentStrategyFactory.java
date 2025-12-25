package com.fintech.payment.strategy;

import com.fintech.common.exception.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class PaymentStrategyFactory {

    private final Map<String, PaymentStrategy> strategyMap = new HashMap<>();

    /**
     * 利用 Spring 的自动注入，将所有实现了 PaymentStrategy 的类收集到 List 中
     */
    @Autowired
    public PaymentStrategyFactory(List<PaymentStrategy> strategies) {
        for (PaymentStrategy strategy : strategies) {
            strategyMap.put(strategy.getChannelCode(), strategy);
        }
    }

    public PaymentStrategy getStrategy(String channelCode) {
        PaymentStrategy strategy = strategyMap.get(channelCode);
        if (strategy == null) {
            throw new BusinessException("暂不支持该支付渠道: " + channelCode);
        }
        return strategy;
    }
}