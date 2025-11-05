package com.newapi.module.ai.controller.admin.usagerecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 使用日志新增/修改 Request VO")
@Data
public class UsageRecordSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "9026")
    private Long id;

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "29625")
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @Schema(description = "用户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "用户名称不能为空")
    private String userName;

    @Schema(description = "令牌ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "22395")
    @NotNull(message = "令牌ID不能为空")
    private Long tokenId;

    @Schema(description = "令牌名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "令牌名称不能为空")
    private String tokenName;

    @Schema(description = "渠道ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27493")
    @NotNull(message = "渠道ID不能为空")
    private Long channelId;

    @Schema(description = "渠道名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "渠道名称不能为空")
    private String channelName;

    @Schema(description = "模型ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24988")
    @NotNull(message = "模型ID不能为空")
    private Long modelId;

    @Schema(description = "模型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "模型名称不能为空")
    private String modelName;

    @Schema(description = "分组ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28440")
    @NotNull(message = "分组ID不能为空")
    private Long groupId;

    @Schema(description = "分组名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "分组名称不能为空")
    private String groupName;

    @Schema(description = "提示tokens", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "提示tokens不能为空")
    private Integer promptTokens;

    @Schema(description = "补全tokens", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "补全tokens不能为空")
    private Integer completionTokens;

    @Schema(description = "总tokens", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "总tokens不能为空")
    private Integer totalTokens;

    @Schema(description = "费用", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "费用不能为空")
    private BigDecimal cost;

    @Schema(description = "请求耗时（毫秒）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "请求耗时（毫秒）不能为空")
    private Long usedTime;

    @Schema(description = "请求IP")
    private String requestIp;

    @Schema(description = "请求时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "请求时间不能为空")
    private LocalDateTime requestTime;

    @Schema(description = "其他信息")
    private String otherInfo;

}