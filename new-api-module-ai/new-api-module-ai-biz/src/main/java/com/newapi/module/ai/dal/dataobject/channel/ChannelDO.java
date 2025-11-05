package com.newapi.module.ai.dal.dataobject.channel;

import com.newapi.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 渠道 DO
 *
 * @author 芋道源码
 */
@TableName("ai_channel")
@KeySequence("ai_channel_seq") 
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChannelDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 渠道类型
     */
    private String type;
    /**
     * API密钥
     */
    private String apiKey;
    /**
     * OpenAI组织ID
     */
    private String openAiOrganization;
    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;
    /**
     * 渠道名称
     */
    private String name;
    /**
     * 权重
     */
    private Long weight;
    /**
     * 测试时间
     */
    private LocalDateTime testTime;
    /**
     * 响应时间（毫秒）
     */
    private Long responseTime;
    /**
     * 基础URL
     */
    private String baseUrl;
    /**
     * 其他配置
     */
    private String other;
    /**
     * 余额
     */
    private BigDecimal balance;
    /**
     * 余额更新时间
     */
    private LocalDateTime balanceUpdatedTime;
    /**
     * 支持的模型列表
     */
    private String models;
    /**
     * 分组
     */
    private String channelGroup;
    /**
     * 已使用配额
     */
    private BigDecimal usedQuota;
    /**
     * 模型映射
     */
    private String modelMapping;
    /**
     * 状态码映射
     */
    private String statusCodeMapping;
    /**
     * 优先级
     */
    private Integer priority;
    /**
     * 自动禁用：0-否，1-是
     */
    private Integer autoBan;
    /**
     * 其他信息
     */
    private String otherInfo;
    /**
     * 标签
     */
    private String tag;
    /**
     * 设置
     */
    private String setting;
    /**
     * 参数覆盖
     */
    private String paramOverride;

}