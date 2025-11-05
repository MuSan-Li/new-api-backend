package com.newapi.module.ai.controller.admin.model.vo;

import com.newapi.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.newapi.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 模型分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ModelPageReqVO extends PageParam {

    @Schema(description = "模型名称", example = "李四")
    private String name;

    @Schema(description = "模型标识")
    private String modelKey;

    @Schema(description = "计费类型：1-按次，2-按量", example = "2")
    private Integer billingType;

    @Schema(description = "单位价格")
    private BigDecimal pricePerUnit;

    @Schema(description = "模型倍率")
    private BigDecimal modelRate;

    @Schema(description = "补全倍率")
    private BigDecimal completionRate;

    @Schema(description = "状态：0-禁用，1-启用", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}