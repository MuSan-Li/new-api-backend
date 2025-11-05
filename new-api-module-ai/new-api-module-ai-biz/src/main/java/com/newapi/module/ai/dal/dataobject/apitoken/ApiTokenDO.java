package com.newapi.module.ai.dal.dataobject.apitoken;

import com.newapi.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * API令牌 DO
 *
 * @author 芋道源码
 */
@TableName("ai_api_token")
@KeySequence("ai_api_token_seq") 
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiTokenDO extends BaseDO {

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
     * 令牌
     */
    private String token;
    /**
     * 令牌名称
     */
    private String name;
    /**
     * 分组ID
     */
    private Long groupId;
    /**
     * 允许使用的模型ID（JSON数组）
     */
    private String allowedModels;
    /**
     * 过期时间
     */
    private LocalDateTime expiresAt;
    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;
    /**
     * 令牌使用额度限制
     */
    private BigDecimal quotaLimit;
    /**
     * 是否无限额度：0-否，1-是
     */
    private Integer isUnlimited;
    /**
     * 已使用额度
     */
    private BigDecimal usedQuota;
    /**
     * 令牌总额度
     */
    private BigDecimal totalQuota;


}