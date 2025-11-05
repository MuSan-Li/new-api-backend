package com.newapi.module.ai.controller.admin.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 模型新增/修改 Request VO")
@Data
public class ModelSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "613")
    private Long id;

    @Schema(description = "模型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "模型名称不能为空")
    private String name;

    @Schema(description = "模型标识", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "模型标识不能为空")
    private String modelKey;

    @Schema(description = "计费类型：1-按次，2-按量", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "计费类型：1-按次，2-按量不能为空")
    private Integer billingType;

    @Schema(description = "单位价格", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "单位价格不能为空")
    private BigDecimal pricePerUnit;

    @Schema(description = "模型倍率", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "模型倍率不能为空")
    private BigDecimal modelRate;

    @Schema(description = "补全倍率", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "补全倍率不能为空")
    private BigDecimal completionRate;

    @Schema(description = "状态：0-禁用，1-启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态：0-禁用，1-启用不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}