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
 * 资金冻结流水表
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Getter
@Setter
@TableName("freeze_log")
@ApiModel(value = "FreezeLog对象", description = "资金冻结流水表")
public class FreezeLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("冻结流水号")
    @TableField("freeze_no")
    private String freezeNo;

    @ApiModelProperty("账户号")
    @TableField("account_no")
    private String accountNo;

    @ApiModelProperty("冻结金额")
    @TableField("amount")
    private BigDecimal amount;

    @ApiModelProperty("类型：1-交易, 2-风控, 3-司法")
    @TableField("freeze_type")
    private Byte freezeType;

    @ApiModelProperty("状态：1-已冻结, 2-已解冻, 3-已转出")
    @TableField("status")
    private Byte status;

    @ApiModelProperty("关联业务单号")
    @TableField("related_biz_no")
    private String relatedBizNo;

    @ApiModelProperty("乐观锁")
    @TableField("version")
    private Integer version;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;
}
