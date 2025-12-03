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
 * 支付渠道配置表
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Getter
@Setter
@TableName("payment_channel")
@ApiModel(value = "PaymentChannel对象", description = "支付渠道配置表")
public class PaymentChannel implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("渠道编码：ALIPAY, WECHAT")
    @TableField("channel_code")
    private String channelCode;

    @ApiModelProperty("渠道名称")
    @TableField("channel_name")
    private String channelName;

    @ApiModelProperty("优先级")
    @TableField("priority")
    private Integer priority;

    @ApiModelProperty("权重")
    @TableField("weight")
    private Integer weight;

    @ApiModelProperty("状态")
    @TableField("status")
    private Byte status;

    @ApiModelProperty("单笔最小")
    @TableField("min_amount")
    private BigDecimal minAmount;

    @ApiModelProperty("单笔最大")
    @TableField("max_amount")
    private BigDecimal maxAmount;

    @ApiModelProperty("单日限额")
    @TableField("daily_limit")
    private BigDecimal dailyLimit;

    @ApiModelProperty("费率")
    @TableField("fee_rate")
    private BigDecimal feeRate;

    @ApiModelProperty("最低手续费")
    @TableField("min_fee")
    private BigDecimal minFee;

    @ApiModelProperty("脱敏配置JSON")
    @TableField("config_json")
    private String configJson;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;
}
