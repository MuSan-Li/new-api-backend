package com.newapi.module.ai.controller.admin.commonconfig.vo;

import com.newapi.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.newapi.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 参数配置分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CommonConfigPageReqVO extends PageParam {

    @Schema(description = "参数分组")
    private String category;

    @Schema(description = "分组名称", example = "赵六")
    private String categoryName;

    @Schema(description = "参数类型", example = "2")
    private Integer type;

    @Schema(description = "参数名称", example = "芋艿")
    private String name;

    @Schema(description = "参数键名")
    private String configKey;

    @Schema(description = "参数键值")
    private String value;

    @Schema(description = "是否可见")
    private Boolean visible;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}