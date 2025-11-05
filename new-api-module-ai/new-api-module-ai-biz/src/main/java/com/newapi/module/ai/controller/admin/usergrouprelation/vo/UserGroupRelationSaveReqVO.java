package com.newapi.module.ai.controller.admin.usergrouprelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 用户分组关联新增/修改 Request VO")
@Data
public class UserGroupRelationSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "11936")
    private Long id;

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8229")
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @Schema(description = "分组ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "14823")
    @NotNull(message = "分组ID不能为空")
    private Long groupId;

}