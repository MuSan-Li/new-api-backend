package com.newapi.module.ai.controller.admin.usergrouprelation.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 用户分组关联 Response VO")
@Data
@ExcelIgnoreUnannotated
public class UserGroupRelationRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "11936")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8229")
    @ExcelProperty("用户ID")
    private Long userId;

    @Schema(description = "分组ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "14823")
    @ExcelProperty("分组ID")
    private Long groupId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}