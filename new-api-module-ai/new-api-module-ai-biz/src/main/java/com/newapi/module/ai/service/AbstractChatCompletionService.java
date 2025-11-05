package com.newapi.module.ai.service;

import com.newapi.module.ai.dal.dataobject.channel.ChannelDO;
import com.newapi.module.ai.model.ChatCompletionRequest;
import com.newapi.module.ai.model.ChatCompletionResponseVO;
import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.util.ObjectUtils;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

/**
 * 聊天完成服务抽象基类
 */
@Slf4j
public abstract class AbstractChatCompletionService implements ChatCompletionService {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    static {
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
    }

    protected final WebClient.Builder webClientBuilder;
    protected final String serviceType;

    protected AbstractChatCompletionService(WebClient.Builder webClientBuilder, String serviceType) {
        this.webClientBuilder = webClientBuilder;
        this.serviceType = serviceType;
    }

    protected String toJsonString(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            log.error("JSON序列化失败", e);
            return obj.toString();
        }
    }

    /**
     * 获取渠道类型
     */
    public String getServiceType() {
        return serviceType;
    }

    /**
     * 创建特定渠道的WebClient
     */
    protected WebClient createWebClientForChannel(ChannelDO channel) {
        return webClientBuilder
                .baseUrl(channel.getBaseUrl())
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    /**
     * 获取聊天完成端点
     */
    protected abstract String getChatCompletionEndpoint();

    /**
     * 获取流式聊天完成端点
     */
    protected abstract String getChatCompletionStreamEndpoint();

    /**
     * 获取模型列表端点
     */
    protected abstract String getListModelsEndpoint();

    /**
     * 转换请求
     */
    protected abstract ChatCompletionRequest convertRequest(ChatCompletionRequest request);

    /**
     * 转换响应
     */
    protected abstract ChatCompletionResponseVO convertResponse(String rawResponse);

    @Override
    public boolean supportsModel(String modelName) {
        // 由实现类判断是否支持特定模型
        return true;
    }

    @Override
    public Mono<List<String>> listModels() {
        // 默认由渠道服务提供模型列表
        return Mono.just(Collections.emptyList());
    }

    @Override
    public Mono<ChatCompletionResponseVO> chatCompletion(ChannelDO channel, ChatCompletionRequest request) {
        if (!channel.getModels().contains(request.getModel())) {
            return Mono.error(new IllegalArgumentException("渠道不支持该模型: " + request.getModel()));
        }

        // 确保流式标志设置为false
        request.setStream(false);

        ChatCompletionRequest convertedRequest = convertRequest(request);
        WebClient webClient = createWebClientForChannel(channel);

        return webClient
                .post()
                .uri(getChatCompletionEndpoint())
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + channel.getApiKey())
                .bodyValue(convertedRequest)
                .retrieve()
                .bodyToMono(String.class)
                .timeout(Duration.ofSeconds(60))
                .doOnError(e -> log.error("渠道[{}]调用失败: {}", channel.getName(), e.getMessage()))
                .map(this::convertResponse)
                .filter(response -> !ObjectUtils.isEmpty(response))
                ;
    }

    @Override
    public Flux<String> chatCompletionStream(ChannelDO channel, ChatCompletionRequest request) {
        if (!channel.getModels().contains(request.getModel())) {
            return Flux.error(new IllegalArgumentException("渠道不支持该模型: " + request.getModel()));
        }

        ChatCompletionRequest convertedRequest = convertRequest(request);
        WebClient webClient = createWebClientForChannel(channel);

        return webClient
                .post()
                .uri(getChatCompletionStreamEndpoint())
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + channel.getApiKey())
                .header(HttpHeaders.ACCEPT, MediaType.TEXT_EVENT_STREAM_VALUE)
                .bodyValue(convertedRequest)
                .retrieve()
                .bodyToFlux(String.class)
                .timeout(Duration.ofMinutes(10))
                .doOnSubscribe(subscription ->
                        log.info("渠道[{}]开始请求, URL: {}, 参数: {}",
                                channel.getName(),
                                getChatCompletionStreamEndpoint(),
                                JSON.toJSONString(convertedRequest)))
                .doOnError(e -> log.error("渠道[{}]流式调用失败: {}", channel.getName(), e.getMessage()))
                // 方案 1：显式指定 handle 的泛型类型
                .<String>handle((data, sink) -> {
                    if ("[DONE]".equals(data)) {
                        sink.next(data);
                    } else {
                        try {
                            ChatCompletionResponseVO response = convertResponse(data);
                            if (response != null) {
                                sink.next(toJsonString(response));
                            } else {
                                log.warn("数据转换结果为 null: {}", data);
                                sink.next(data);
                            }
                        } catch (Exception e) {
                            log.error("数据转换失败: {}", data);
                            sink.next(data);
                        }
                    }

                })
                .doOnComplete(() -> log.info("请求成功结束"))
                .doOnError(e -> log.error("流处理异常", e));
    }


}

