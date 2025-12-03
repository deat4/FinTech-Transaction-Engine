package com.fintech.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 接口幂等记录表
 * </p>
 *
 * @author Fintech-Arch
 * @since 2025-12-03
 */
@Getter
@Setter
@TableName("idempotent_record")
@ApiModel(value = "IdempotentRecord对象", description = "接口幂等记录表")
public class IdempotentRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("应用ID")
    @TableField("app_id")
    private String appId;

    @ApiModelProperty("幂等键")
    @TableField("biz_key")
    private String bizKey;

    @ApiModelProperty("请求指纹")
    @TableField("request_hash")
    private String requestHash;

    @ApiModelProperty("0-处理中, 1-成功, 2-失败")
    @TableField("status")
    private Byte status;

    @ApiModelProperty("处理结果JSON")
    @TableField("response_data")
    private String responseData;

    @ApiModelProperty("过期时间")
    @TableField("expire_time")
    private LocalDateTime expireTime;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;
}
