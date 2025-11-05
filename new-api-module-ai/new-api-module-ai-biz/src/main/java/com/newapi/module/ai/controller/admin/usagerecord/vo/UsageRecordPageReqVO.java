package com.newapi.module.ai.controller.admin.usagerecord.vo;

import com.newapi.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.newapi.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 使用日志分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class UsageRecordPageReqVO extends PageParam {

    @Schema(description = "用户ID", example = "29625")
    private Long userId;

    @Schema(description = "用户名称", example = "张三")
    private String userName;

    @Schema(description = "令牌ID", example = "22395")
    private Long tokenId;

    @Schema(description = "令牌名称", example = "芋艿")
    private String tokenName;

    @Schema(description = "渠道ID", example = "27493")
    private Long channelId;

    @Schema(description = "渠道名称", example = "赵六")
    private String channelName;

    @Schema(description = "模型ID", example = "24988")
    private Long modelId;

    @Schema(description = "模型名称", example = "王五")
    private String modelName;

    @Schema(description = "分组ID", example = "28440")
    private Long groupId;

    @Schema(description = "分组名称", example = "芋艿")
    private String groupName;

    @Schema(description = "提示tokens")
    private Integer promptTokens;

    @Schema(description = "补全tokens")
    private Integer completionTokens;

    @Schema(description = "总tokens")
    private Integer totalTokens;

    @Schema(description = "费用")
    private BigDecimal cost;

    @Schema(description = "请求耗时（毫秒）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Long[] usedTime;

    @Schema(description = "请求IP")
    private String requestIp;

    @Schema(description = "请求时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] requestTime;

    @Schema(description = "其他信息")
    private String otherInfo;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}