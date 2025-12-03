package com.fintech.common.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum GlobalErrorCode implements IErrorCode {

    SUCCESS("00000", "系统处理成功"),

    // A类：系统级错误 (用户不可见详情，通常触发报警)
    SYSTEM_ERROR("A0001", "系统执行出错"),
    PARAM_VALID_ERROR("A0002", "参数校验失败"),

    // B类：业务级错误 (可以直接展示给用户)
    BIZ_ERROR("B0001", "通用业务异常"),
    BALANCE_INSUFFICIENT("B0101", "账户余额不足"), // 你的扣款逻辑需要用这个
    ACCOUNT_NOT_EXIST("B0102", "账户不存在"),
    ACCOUNT_STATUS_ERROR("B0103", "账户状态异常"),
    CONCURRENT_UPDATE_ERROR("B0104", "并发更新失败，请重试");

    private final String code;
    private final String message;
}