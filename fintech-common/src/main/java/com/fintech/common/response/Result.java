package com.fintech.common.response;

import com.fintech.common.exception.GlobalErrorCode;
import com.fintech.common.exception.IErrorCode;
import lombok.Data;
import org.slf4j.MDC;

import java.io.Serializable;

@Data
public class Result<T> implements Serializable {

    private String code;
    private String message;
    private T data;

    // 链路追踪ID，非常重要！
    private String traceId;
    private long timestamp;

    public Result() {
        this.timestamp = System.currentTimeMillis();
        // 如果使用了日志门面，自动获取 traceId
        this.traceId = MDC.get("traceId");
    }

    // --- 成功静态方法 ---

    public static <T> Result<T> success() {
        return success(null);
    }

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(GlobalErrorCode.SUCCESS.getCode());
        result.setMessage(GlobalErrorCode.SUCCESS.getMessage());
        result.setData(data);
        return result;
    }

    // --- 失败静态方法 ---

    public static <T> Result<T> fail(IErrorCode errorCode) {
        Result<T> result = new Result<>();
        result.setCode(errorCode.getCode());
        result.setMessage(errorCode.getMessage());
        return result;
    }

    public static <T> Result<T> fail(String message) {
        Result<T> result = new Result<>();
        result.setCode(GlobalErrorCode.BIZ_ERROR.getCode());
        result.setMessage(message);
        return result;
    }
}