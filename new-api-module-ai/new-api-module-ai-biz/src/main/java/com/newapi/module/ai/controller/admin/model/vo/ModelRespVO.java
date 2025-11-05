package com.newapi.module.ai.controller.admin.model.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 模型 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ModelRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "613")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "模型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("模型名称")
    private String name;

    @Schema(description = "模型标识", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("模型标识")
    private String modelKey;

    @Schema(description = "计费类型：1-按次，2-按量", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("计费类型：1-按次，2-按量")
    private Integer billingType;

    @Schema(description = "单位价格", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单位价格")
    private BigDecimal pricePerUnit;

    @Schema(description = "模型倍率", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("模型倍率")
    private BigDecimal modelRate;

    @Schema(description = "补全倍率", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("补全倍率")
    private BigDecimal completionRate;

    @Schema(description = "状态：0-禁用，1-启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态：0-禁用，1-启用")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}