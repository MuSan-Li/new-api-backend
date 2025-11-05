package com.newapi.module.ai.controller.admin.modelgroupaccess.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 模型分组访问权限新增/修改 Request VO")
@Data
public class ModelGroupAccessSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "30859")
    private Long id;

    @Schema(description = "模型ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "599")
    @NotNull(message = "模型ID不能为空")
    private Long modelId;

    @Schema(description = "分组ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17624")
    @NotNull(message = "分组ID不能为空")
    private Long groupId;

}