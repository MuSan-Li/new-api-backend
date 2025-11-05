package com.newapi.module.ai.dal.dataobject.usergroup;

import com.newapi.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 用户分组 DO
 *
 * @author 芋道源码
 */
@TableName("ai_user_group")
@KeySequence("ai_user_group_seq") 
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserGroupDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 分组名称
     */
    private String name;
    /**
     * 分组倍率
     */
    private BigDecimal groupRate;
    /**
     * 是否用户可自选：0-否，1-是
     */
    private Integer isSelfSelectable;
    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}