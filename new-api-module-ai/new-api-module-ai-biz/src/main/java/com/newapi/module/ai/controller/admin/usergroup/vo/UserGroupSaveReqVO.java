package com.newapi.module.ai.controller.admin.usergroup.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 用户分组新增/修改 Request VO")
@Data
public class UserGroupSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2804")
    private Long id;

    @Schema(description = "分组名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "分组名称不能为空")
    private String name;

    @Schema(description = "分组倍率", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "分组倍率不能为空")
    private BigDecimal groupRate;

    @Schema(description = "是否用户可自选：0-否，1-是", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否用户可自选：0-否，1-是不能为空")
    private Integer isSelfSelectable;

    @Schema(description = "状态：0-禁用，1-启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态：0-禁用，1-启用不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}