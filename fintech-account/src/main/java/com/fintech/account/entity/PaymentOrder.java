package com.fintech.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 支付订单表
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Getter
@Setter
@TableName("payment_order")
@ApiModel(value = "PaymentOrder对象", description = "支付订单表")
public class PaymentOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("系统内部单号")
    @TableField("order_no")
    private String orderNo;

    @ApiModelProperty("上游业务流水号(幂等键)")
    @TableField("biz_no")
    private String bizNo;

    @ApiModelProperty("发起用户ID")
    @TableField("user_id")
    private String userId;

    @ApiModelProperty("关联账户号")
    @TableField("account_no")
    private String accountNo;

    @ApiModelProperty("交易金额")
    @TableField("amount")
    private BigDecimal amount;

    @ApiModelProperty("支付渠道: ALIPAY, WECHAT")
    @TableField("channel_code")
    private String channelCode;

    @ApiModelProperty("业务类型：TOPUP-充值, WITHDRAW-提现, TRANSFER-转账")
    @TableField("biz_type")
    private String bizType;

    @ApiModelProperty("0-初始, 10-处理中, 20-成功, 30-失败, 40-已关单")
    @TableField("status")
    private Byte status;

    @ApiModelProperty("第三方渠道单号(对账用)")
    @TableField("channel_order_no")
    private String channelOrderNo;

    @ApiModelProperty("异步通知地址")
    @TableField("notify_url")
    private String notifyUrl;

    @ApiModelProperty("错误码")
    @TableField("error_code")
    private String errorCode;

    @ApiModelProperty("错误信息")
    @TableField("error_msg")
    private String errorMsg;

    @ApiModelProperty("扩展信息JSON")
    @TableField("extend_info")
    private String extendInfo;

    @ApiModelProperty("乐观锁")
    @TableField("version")
    private Integer version;

    @ApiModelProperty("订单过期时间")
    @TableField("expire_time")
    private LocalDateTime expireTime;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;
}
