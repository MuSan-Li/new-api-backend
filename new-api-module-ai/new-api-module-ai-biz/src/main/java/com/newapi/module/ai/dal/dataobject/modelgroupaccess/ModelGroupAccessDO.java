package com.newapi.module.ai.dal.dataobject.modelgroupaccess;

import com.newapi.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 模型分组访问权限 DO
 *
 * @author 芋道源码
 */
@TableName("ai_model_group_access")
@KeySequence("ai_model_group_access_seq") 
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ModelGroupAccessDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 模型ID
     */
    private Long modelId;
    /**
     * 分组ID
     */
    private Long groupId;

}