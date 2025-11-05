package com.newapi.module.ai.service;

import com.newapi.module.ai.model.AiChannel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * AI渠道服务接口
 */
public interface AiChannelService {

    /**
     * 获取所有启用的渠道
     */
    Flux<AiChannel> getAllEnabledChannels();

    /**
     * 根据ID获取渠道
     */
    Mono<AiChannel> getChannelById(Long id);

    /**
     * 根据类型获取所有启用的渠道
     */
    Flux<AiChannel> getEnabledChannelsByType(String type);

    /**
     * 根据模型名称获取所有支持该模型的启用渠道
     */
    Flux<AiChannel> getEnabledChannelsByModel(String modelName);

    /**
     * 添加渠道
     */
    Mono<AiChannel> addChannel(AiChannel channel);

    /**
     * 更新渠道
     */
    Mono<AiChannel> updateChannel(Long id, AiChannel channel);

    /**
     * 删除渠道
     */
    Mono<Void> deleteChannel(Long id);

    /**
     * 启用/禁用渠道
     */
    Mono<AiChannel> toggleChannelStatus(Long id, Boolean enabled);

    /**
     * 更新渠道权重
     */
    Mono<AiChannel> updateChannelWeight(Long id, Integer weight);

    /**
     * 基于权重选择一个支持指定模型的渠道
     */
    Mono<AiChannel> selectChannelByModelWithWeightedRandom(String modelName);
} 