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
 * 资金账户表
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Getter
@Setter
@TableName("account")
@ApiModel(value = "Account对象", description = "资金账户表")
public class Account implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("账户编号（全局唯一）")
    @TableField("account_no")
    private String accountNo;

    @ApiModelProperty("用户ID")
    @TableField("user_id")
    private String userId;

    @ApiModelProperty("可用余额")
    @TableField("balance")
    private BigDecimal balance;

    @ApiModelProperty("交易冻结金额")
    @TableField("freeze_amount_trade")
    private BigDecimal freezeAmountTrade;

    @ApiModelProperty("风控冻结金额")
    @TableField("freeze_amount_risk")
    private BigDecimal freezeAmountRisk;

    @ApiModelProperty("司法冻结金额")
    @TableField("freeze_amount_judicial")
    private BigDecimal freezeAmountJudicial;

    @ApiModelProperty("会计类型：1-资产类(系统), 2-负债类(用户), 3-权益类")
    @TableField("accounting_type")
    private Byte accountingType;

    @ApiModelProperty("业务类型：1-个人, 2-商户, 3-内部调节户")
    @TableField("account_type")
    private Byte accountType;

    @ApiModelProperty("状态：1-正常, 2-单向冻结, 3-全额冻结, 4-注销")
    @TableField("status")
    private Byte status;

    @ApiModelProperty("币种")
    @TableField("currency")
    private String currency;

    @ApiModelProperty("乐观锁版本号")
    @TableField("version")
    private Integer version;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty("更新时间")
    @TableField("update_time")
    private LocalDateTime updateTime;
}
