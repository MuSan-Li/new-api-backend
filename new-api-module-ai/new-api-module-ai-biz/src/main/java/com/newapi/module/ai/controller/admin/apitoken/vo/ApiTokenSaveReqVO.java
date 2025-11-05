package com.newapi.module.ai.controller.admin.apitoken.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - API令牌新增/修改 Request VO")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiTokenSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "9511")
    private Long id;

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4238")
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @Schema(description = "令牌", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "令牌不能为空")
    private String token;

    @Schema(description = "令牌名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "令牌名称不能为空")
    private String name;

    @Schema(description = "分组ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10633")
    @NotNull(message = "分组ID不能为空")
    private Long groupId;

    @Schema(description = "允许使用的模型ID（JSON数组）")
    private String allowedModels;

    @Schema(description = "过期时间")
    private LocalDateTime expiresAt;

    @Schema(description = "状态：0-禁用，1-启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态：0-禁用，1-启用不能为空")
    private Integer status;

    @Schema(description = "令牌使用额度限制")
    private BigDecimal quotaLimit;

    @Schema(description = "是否无限额度：0-否，1-是", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否无限额度：0-否，1-是不能为空")
    private Integer isUnlimited;

    @Schema(description = "已使用额度", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "已使用额度不能为空")
    private BigDecimal usedQuota;

    @Schema(description = "令牌总额度")
    private BigDecimal totalQuota;

}