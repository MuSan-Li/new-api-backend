package com.newapi.module.ai.dal.dataobject.usergrouprelation;

import com.newapi.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 用户分组关联 DO
 *
 * @author 芋道源码
 */
@TableName("ai_user_group_relation")
@KeySequence("ai_user_group_relation_seq") 
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserGroupRelationDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 用户ID
     */
    private Long userId;
    /**
     * 分组ID
     */
    private Long groupId;

}