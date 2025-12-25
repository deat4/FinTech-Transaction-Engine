package com.fintech.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 支付单状态枚举
 * 对应数据库 payment_order 表的 status 字段
 */
@Getter
@AllArgsConstructor
public enum PaymentStatus {

    // 间隔设计(0, 10, 20...)是为了方便后续插入中间状态(如: 风控审核中)

    INITIAL(0, "待支付"),       // 订单刚创建，未调起渠道

    PROCESSING(10, "支付中"),    // 已请求上游渠道(支付宝/微信)，等待结果

    SUCCESS(20, "支付成功"),     // 明确收到渠道成功的通知

    FAIL(30, "支付失败"),        // 明确收到渠道失败的通知，或余额不足等

    CLOSED(40, "超时关单");      // 超过有效期未支付，系统自动关闭

    private final int code;
    private final String desc;

    /**
     * 辅助方法：根据数字获取枚举（MyBatis TypeHandler 可能用到）
     */
    public static PaymentStatus getByCode(Integer code) {
        if (code == null) return null;
        for (PaymentStatus status : values()) {
            if (status.getCode() == code) {
                return status;
            }
        }
        return null; // 或者 throw Exception
    }
}