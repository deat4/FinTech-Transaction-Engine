package com.fintech.payment.fsm;

import com.fintech.common.enums.PaymentEvent;
import com.fintech.common.enums.PaymentStatus;
import com.fintech.common.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 支付状态机管理器
 * 核心职责：集中管理订单状态的流转规则，严禁非法跳转。
 */
@Component
@Slf4j
public class PaymentStateMachine {

    /**
     * 获取下一个合法的状态
     *
     * @param currentStatus 当前数据库里的订单状态
     * @param event         当前发生的动作（事件）
     * @return 转换后的新状态
     * @throws BusinessException 如果流转不合法，直接抛异常回滚事务
     */
    public PaymentStatus getNextStatus(PaymentStatus currentStatus, PaymentEvent event) {

        // 1. 【正向流程】 创建订单 -> 去支付
        // 场景：用户刚下单，系统准备调用支付宝
        if (currentStatus == PaymentStatus.INITIAL && event == PaymentEvent.PAY_PROCESS) {
            return PaymentStatus.PROCESSING;
        }

        // 2. 【正向流程】 支付中 -> 支付成功
        // 场景：支付宝回调通知我们“扣款成功”
        if (currentStatus == PaymentStatus.PROCESSING && event == PaymentEvent.PAY_SUCCESS) {
            return PaymentStatus.SUCCESS;
        }

        // 3. 【逆向流程】 支付中 -> 支付失败
        // 场景：支付宝回调通知“余额不足”或 Account 服务扣款失败
        if (currentStatus == PaymentStatus.PROCESSING && event == PaymentEvent.PAY_FAIL) {
            return PaymentStatus.FAIL;
        }

        // 4. 【关单流程】 待支付 -> 超时关单
        // 场景：用户下单后 15 分钟没付款，定时任务触发关单
        if (currentStatus == PaymentStatus.INITIAL && event == PaymentEvent.PAY_CLOSE) {
            return PaymentStatus.CLOSED;
        }

        // 5. 【关单流程】 支付中 -> 超时关单 (需谨慎)
        // 场景：一直没收到渠道回调，最终系统判定超时
        if (currentStatus == PaymentStatus.PROCESSING && event == PaymentEvent.PAY_CLOSE) {
            return PaymentStatus.CLOSED;
        }

        // 🚨 严防死守：如果没有匹配上面的规则，说明有人试图进行非法操作
        // 例如：想把“FAIL”变成“SUCCESS”，或者“CLOSED”变成“PROCESSING”
        log.error("非法状态流转警告: current={}, event={}", currentStatus, event);
        throw new BusinessException("状态流转异常: 当前状态[" + currentStatus.getDesc() +
                "] 不允许执行 [" + event + "] 操作");
    }
}