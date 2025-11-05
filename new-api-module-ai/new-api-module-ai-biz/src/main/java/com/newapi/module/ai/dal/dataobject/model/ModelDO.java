package com.newapi.module.ai.dal.dataobject.model;

import com.newapi.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 模型 DO
 *
 * @author 芋道源码
 */
@TableName("ai_model")
@KeySequence("ai_model_seq") 
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ModelDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 模型名称
     */
    private String name;
    /**
     * 模型标识
     */
    private String modelKey;
    /**
     * 计费类型：1-按次，2-按量
     */
    private Integer billingType;
    /**
     * 单位价格
     */
    private BigDecimal pricePerUnit;
    /**
     * 模型倍率
     */
    private BigDecimal modelRate;
    /**
     * 补全倍率
     */
    private BigDecimal completionRate;
    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}