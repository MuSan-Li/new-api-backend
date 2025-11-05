package com.newapi.module.ai.controller.admin.channel.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 渠道 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ChannelRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32012")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "渠道类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("渠道类型")
    private String type;

    @Schema(description = "API密钥", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("API密钥")
    private String apiKey;

    @Schema(description = "OpenAI组织ID")
    @ExcelProperty("OpenAI组织ID")
    private String openAiOrganization;

    @Schema(description = "状态：0-禁用，1-启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态：0-禁用，1-启用")
    private Integer status;

    @Schema(description = "渠道名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("渠道名称")
    private String name;

    @Schema(description = "权重")
    @ExcelProperty("权重")
    private Long weight;

    @Schema(description = "测试时间")
    @ExcelProperty("测试时间")
    private LocalDateTime testTime;

    @Schema(description = "响应时间（毫秒）")
    @ExcelProperty("响应时间（毫秒）")
    private Long responseTime;

    @Schema(description = "基础URL", example = "https://www.iocoder.cn")
    @ExcelProperty("基础URL")
    private String baseUrl;

    @Schema(description = "其他配置")
    @ExcelProperty("其他配置")
    private String other;

    @Schema(description = "余额")
    @ExcelProperty("余额")
    private BigDecimal balance;

    @Schema(description = "余额更新时间")
    @ExcelProperty("余额更新时间")
    private LocalDateTime balanceUpdatedTime;

    @Schema(description = "支持的模型列表")
    @ExcelProperty("支持的模型列表")
    private String models;

    @Schema(description = "分组")
    @ExcelProperty("分组")
    private String channelGroup;

    @Schema(description = "已使用配额")
    @ExcelProperty("已使用配额")
    private BigDecimal usedQuota;

    @Schema(description = "模型映射")
    @ExcelProperty("模型映射")
    private String modelMapping;

    @Schema(description = "状态码映射")
    @ExcelProperty("状态码映射")
    private String statusCodeMapping;

    @Schema(description = "优先级")
    @ExcelProperty("优先级")
    private Integer priority;

    @Schema(description = "自动禁用：0-否，1-是")
    @ExcelProperty("自动禁用：0-否，1-是")
    private Integer autoBan;

    @Schema(description = "其他信息")
    @ExcelProperty("其他信息")
    private String otherInfo;

    @Schema(description = "标签")
    @ExcelProperty("标签")
    private String tag;

    @Schema(description = "设置")
    @ExcelProperty("设置")
    private String setting;

    @Schema(description = "参数覆盖")
    @ExcelProperty("参数覆盖")
    private String paramOverride;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}