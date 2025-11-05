package com.newapi.module.ai.model;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.HashSet;
import java.util.Set;

/**
 * AI渠道实体类
 */
@Data
@Accessors(chain = true)
public class AiChannel {
    /**
     * 渠道ID
     */
    private Long id;

    /**
     * 渠道名称
     */
    private String name;

    /**
     * 渠道类型 (如: OPENAI, DEEPSEEK, CLAUDE)
     */
    private String type;

    /**
     * 渠道基础URL
     */
    private String baseUrl;

    /**
     * API密钥
     */
    private String apiKey;

    /**
     * 权重 (0-100)，用于负载均衡
     */
    private Integer weight = 100;

    /**
     * 是否启用
     */
    private Boolean enabled = true;

    /**
     * 超时时间（秒）
     */
    private Integer timeout = 60;

    /**
     * 最大并发请求数
     */
    private Integer maxConcurrentRequests = 10;

    /**
     * 支持的模型列表
     */
    private Set<String> supportedModels = new HashSet<>();
} 