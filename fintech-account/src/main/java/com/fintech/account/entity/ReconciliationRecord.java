package com.fintech.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 每日对账记录表
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Getter
@Setter
@TableName("reconciliation_record")
@ApiModel(value = "ReconciliationRecord对象", description = "每日对账记录表")
public class ReconciliationRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("对账日期")
    @TableField("recon_date")
    private LocalDate reconDate;

    @ApiModelProperty("账户号")
    @TableField("account_no")
    private String accountNo;

    @ApiModelProperty("当前系统余额")
    @TableField("balance_system")
    private BigDecimal balanceSystem;

    @ApiModelProperty("流水计算余额")
    @TableField("balance_ledger")
    private BigDecimal balanceLedger;

    @ApiModelProperty("渠道侧余额(若有)")
    @TableField("balance_channel")
    private BigDecimal balanceChannel;

    @ApiModelProperty("差异金额")
    @TableField("diff_amount")
    private BigDecimal diffAmount;

    @ApiModelProperty("0-初始, 1-平账, 2-差异, 3-已调账")
    @TableField("status")
    private Byte status;

    @ApiModelProperty("差异说明")
    @TableField("remark")
    private String remark;

    @ApiModelProperty("调账操作人")
    @TableField("operator")
    private String operator;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;
}
