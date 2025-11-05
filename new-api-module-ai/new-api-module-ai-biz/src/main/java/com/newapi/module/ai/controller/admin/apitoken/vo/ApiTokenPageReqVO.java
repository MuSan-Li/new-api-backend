package com.newapi.module.ai.controller.admin.apitoken.vo;

import com.newapi.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.newapi.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - API令牌分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ApiTokenPageReqVO extends PageParam {

    @Schema(description = "用户ID", example = "4238")
    private Long userId;

    @Schema(description = "令牌")
    private String token;

    @Schema(description = "令牌名称", example = "芋艿")
    private String name;

    @Schema(description = "分组ID", example = "10633")
    private Long groupId;

    @Schema(description = "允许使用的模型ID（JSON数组）")
    private String allowedModels;

    @Schema(description = "过期时间")
    private LocalDateTime expiresAt;

    @Schema(description = "状态：0-禁用，1-启用", example = "2")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "令牌使用额度限制")
    private BigDecimal quotaLimit;

    @Schema(description = "是否无限额度：0-否，1-是")
    private Integer isUnlimited;

    @Schema(description = "已使用额度")
    private BigDecimal usedQuota;

    @Schema(description = "令牌总额度")
    private BigDecimal totalQuota;

}