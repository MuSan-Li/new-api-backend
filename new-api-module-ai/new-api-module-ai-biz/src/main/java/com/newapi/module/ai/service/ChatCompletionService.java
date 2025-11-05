package com.newapi.module.ai.service;

import com.newapi.module.ai.dal.dataobject.channel.ChannelDO;
import com.newapi.module.ai.model.ChatCompletionRequest;
import com.newapi.module.ai.model.ChatCompletionResponseVO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

/**
 * 聊天完成服务接口 - 策略模式的基础接口
 */
public interface ChatCompletionService {

    /**
     * 执行非流式聊天完成请求
     *
     * @param channel 渠道信息
     * @param request 聊天完成请求
     * @return 聊天完成响应
     */
    Mono<ChatCompletionResponseVO> chatCompletion(ChannelDO channel, ChatCompletionRequest request);

    /**
     * 执行流式聊天完成请求
     *
     * @param channel 渠道信息
     * @param request 聊天完成请求
     * @return 聊天完成响应流
     */
    Flux<String> chatCompletionStream(ChannelDO channel, ChatCompletionRequest request);

    /**
     * 获取支持的模型列表
     *
     * @return 模型列表
     */
    Mono<List<String>> listModels();

    /**
     * 判断是否支持指定模型
     *
     * @param modelName 模型名称
     * @return 是否支持
     */
    boolean supportsModel(String modelName);
} 