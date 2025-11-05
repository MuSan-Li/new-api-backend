package com.newapi.module.ai.dal.dataobject.usagerecord;

import com.newapi.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 使用日志 DO
 *
 * @author 芋道源码
 */
@TableName("ai_usage_record")
@KeySequence("ai_usage_record_seq") 
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsageRecordDO extends BaseDO {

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
     * 用户名称
     */
    private String userName;
    /**
     * 令牌ID
     */
    private Long tokenId;
    /**
     * 令牌名称
     */
    private String tokenName;
    /**
     * 渠道ID
     */
    private Long channelId;
    /**
     * 渠道名称
     */
    private String channelName;
    /**
     * 模型ID
     */
    private Long modelId;
    /**
     * 模型名称
     */
    private String modelName;
    /**
     * 分组ID
     */
    private Long groupId;
    /**
     * 分组名称
     */
    private String groupName;
    /**
     * 提示tokens
     */
    private Integer promptTokens;
    /**
     * 补全tokens
     */
    private Integer completionTokens;
    /**
     * 总tokens
     */
    private Integer totalTokens;
    /**
     * 费用
     */
    private BigDecimal cost;
    /**
     * 请求耗时（毫秒）
     */
    private Long usedTime;
    /**
     * 请求IP
     */
    private String requestIp;
    /**
     * 请求时间
     */
    private LocalDateTime requestTime;
    /**
     * 其他信息
     */
    private String otherInfo;

}