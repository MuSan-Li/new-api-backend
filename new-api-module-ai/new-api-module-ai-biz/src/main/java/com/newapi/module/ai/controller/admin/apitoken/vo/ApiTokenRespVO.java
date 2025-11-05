package com.newapi.module.ai.controller.admin.apitoken.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - API令牌 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ApiTokenRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "9511")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4238")
    @ExcelProperty("用户ID")
    private Long userId;

    @Schema(description = "令牌", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("令牌")
    private String token;

    @Schema(description = "令牌名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("令牌名称")
    private String name;

    @Schema(description = "分组ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10633")
    @ExcelProperty("分组ID")
    private Long groupId;

    @Schema(description = "允许使用的模型ID（JSON数组）")
    @ExcelProperty("允许使用的模型ID（JSON数组）")
    private String allowedModels;

    @Schema(description = "过期时间")
    @ExcelProperty("过期时间")
    private LocalDateTime expiresAt;

    @Schema(description = "状态：0-禁用，1-启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态：0-禁用，1-启用")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "令牌使用额度限制")
    @ExcelProperty("令牌使用额度限制")
    private BigDecimal quotaLimit;

    @Schema(description = "是否无限额度：0-否，1-是", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否无限额度：0-否，1-是")
    private Integer isUnlimited;

    @Schema(description = "已使用额度", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("已使用额度")
    private BigDecimal usedQuota;

    @Schema(description = "令牌总额度")
    @ExcelProperty("令牌总额度")
    private BigDecimal totalQuota;

}