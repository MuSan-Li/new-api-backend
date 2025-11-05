package com.newapi.module.ai.model;

import lombok.Data;

/**
 * Token 使用统计信息
 */
@Data
public class Usage {
    /**
     * 提示词消耗的 token 数量
     */
    private int promptTokens;

    /**
     * 补全消耗的 token 数量
     */
    private int completionTokens;

    /**
     * 总消耗的 token 数量
     */
    private int totalTokens;

    /**
     * 提示词缓存命中的 token 数量
     */
    private int promptCacheHitTokens;

    /**
     * 工具调用次数
     */
    private int toolCount;
} 