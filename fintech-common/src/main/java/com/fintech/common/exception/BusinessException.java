package com.fintech.common.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {

    private final String code;
    private final String message;

    /**
     * 使用枚举构造（推荐）
     * e.g. throw new BusinessException(GlobalErrorCode.BALANCE_INSUFFICIENT);
     */
    public BusinessException(IErrorCode errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
        this.message = errorCode.getMessage();
    }

    /**
     * 使用枚举 + 自定义消息
     */
    public BusinessException(IErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.getCode();
        this.message = message;
    }

    /**
     * 直接抛出消息（默认使用 B0001）
     */
    public BusinessException(String message) {
        super(message);
        this.code = GlobalErrorCode.BIZ_ERROR.getCode();
        this.message = message;
    }
}