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
 * 会计分录流水表
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Getter
@Setter
@TableName("transaction_log")
@ApiModel(value = "TransactionLog对象", description = "会计分录流水表")
public class TransactionLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("全局交易单号(关联同一笔交易的多条分录)")
    @TableField("tx_id")
    private String txId;

    @ApiModelProperty("子分录号(主键级唯一)")
    @TableField("sub_tx_id")
    private String subTxId;

    @ApiModelProperty("变动账户")
    @TableField("account_no")
    private String accountNo;

    @ApiModelProperty("对手账户")
    @TableField("opposite_account_no")
    private String oppositeAccountNo;

    @ApiModelProperty("交易类型")
    @TableField("tx_type")
    private String txType;

    @ApiModelProperty("关联 payment_order.order_no")
    @TableField("biz_order_no")
    private String bizOrderNo;

    @ApiModelProperty("变动金额(绝对值)")
    @TableField("amount")
    private BigDecimal amount;

    @ApiModelProperty("方向：DEBIT-借, CREDIT-贷")
    @TableField("direction")
    private String direction;

    @ApiModelProperty("变动后余额")
    @TableField("balance_after")
    private BigDecimal balanceAfter;

    @ApiModelProperty("交易发生时间")
    @TableField("tx_time")
    private LocalDateTime txTime;

    @ApiModelProperty("备注")
    @TableField("remark")
    private String remark;

    @TableField("create_time")
    private LocalDateTime createTime;
}
