package com.newapi.module.ai.controller.admin.modelgroupaccess.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 模型分组访问权限 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ModelGroupAccessRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "30859")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "模型ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "599")
    @ExcelProperty("模型ID")
    private Long modelId;

    @Schema(description = "分组ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17624")
    @ExcelProperty("分组ID")
    private Long groupId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}