package com.newapi.module.ai.controller.admin.channel.vo;

import com.newapi.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.newapi.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 渠道分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ChannelPageReqVO extends PageParam {

    @Schema(description = "渠道类型", example = "2")
    private String type;

    @Schema(description = "API密钥")
    private String apiKey;

    @Schema(description = "OpenAI组织ID")
    private String openAiOrganization;

    @Schema(description = "状态：0-禁用，1-启用", example = "2")
    private Integer status;

    @Schema(description = "渠道名称", example = "王五")
    private String name;

    @Schema(description = "权重")
    private Long weight;

    @Schema(description = "测试时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] testTime;

    @Schema(description = "响应时间（毫秒）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] responseTime;

    @Schema(description = "基础URL", example = "https://www.iocoder.cn")
    private String baseUrl;

    @Schema(description = "其他配置")
    private String other;

    @Schema(description = "余额")
    private BigDecimal balance;

    @Schema(description = "余额更新时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] balanceUpdatedTime;

    @Schema(description = "支持的模型列表")
    private String models;

    @Schema(description = "分组")
    private String channelGroup;

    @Schema(description = "已使用配额")
    private BigDecimal usedQuota;

    @Schema(description = "模型映射")
    private String modelMapping;

    @Schema(description = "状态码映射")
    private String statusCodeMapping;

    @Schema(description = "优先级")
    private Integer priority;

    @Schema(description = "自动禁用：0-否，1-是")
    private Integer autoBan;

    @Schema(description = "其他信息")
    private String otherInfo;

    @Schema(description = "标签")
    private String tag;

    @Schema(description = "设置")
    private String setting;

    @Schema(description = "参数覆盖")
    private String paramOverride;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}