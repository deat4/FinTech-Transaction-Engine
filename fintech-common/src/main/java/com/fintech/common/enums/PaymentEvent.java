package com.fintech.common.enums;

/**
 * 支付状态机驱动事件
 * 用于描述“发生了什么动作”，从而驱动状态流转
 */
public enum PaymentEvent {

    // --- 正向流程 ---

    PAY_CREATE,   // 动作：创建支付单 (State: NULL -> INITIAL)

    PAY_PROCESS,  // 动作：去支付/调用渠道 (State: INITIAL -> PROCESSING)

    PAY_SUCCESS,  // 动作：渠道回调成功 (State: PROCESSING -> SUCCESS)

    // --- 异常/逆向流程 ---

    PAY_FAIL,     // 动作：渠道回调失败/余额不足 (State: PROCESSING -> FAIL)

    PAY_CLOSE     // 动作：超时关单/取消 (State: INITIAL/PROCESSING -> CLOSED)
}