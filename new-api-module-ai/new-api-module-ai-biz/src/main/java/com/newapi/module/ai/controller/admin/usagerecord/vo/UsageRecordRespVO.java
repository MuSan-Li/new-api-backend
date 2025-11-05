package com.newapi.module.ai.controller.admin.usagerecord.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 使用日志 Response VO")
@Data
@ExcelIgnoreUnannotated
public class UsageRecordRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "9026")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "29625")
    @ExcelProperty("用户ID")
    private Long userId;

    @Schema(description = "用户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("用户名称")
    private String userName;

    @Schema(description = "令牌ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "22395")
    @ExcelProperty("令牌ID")
    private Long tokenId;

    @Schema(description = "令牌名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("令牌名称")
    private String tokenName;

    @Schema(description = "渠道ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27493")
    @ExcelProperty("渠道ID")
    private Long channelId;

    @Schema(description = "渠道名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("渠道名称")
    private String channelName;

    @Schema(description = "模型ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24988")
    @ExcelProperty("模型ID")
    private Long modelId;

    @Schema(description = "模型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("模型名称")
    private String modelName;

    @Schema(description = "分组ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28440")
    @ExcelProperty("分组ID")
    private Long groupId;

    @Schema(description = "分组名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("分组名称")
    private String groupName;

    @Schema(description = "提示tokens", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("提示tokens")
    private Integer promptTokens;

    @Schema(description = "补全tokens", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("补全tokens")
    private Integer completionTokens;

    @Schema(description = "总tokens", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("总tokens")
    private Integer totalTokens;

    @Schema(description = "费用", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("费用")
    private BigDecimal cost;

    @Schema(description = "请求耗时（毫秒）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("请求耗时（毫秒）")
    private Long usedTime;

    @Schema(description = "请求IP")
    @ExcelProperty("请求IP")
    private String requestIp;

    @Schema(description = "请求时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("请求时间")
    private LocalDateTime requestTime;

    @Schema(description = "其他信息")
    @ExcelProperty("其他信息")
    private String otherInfo;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}