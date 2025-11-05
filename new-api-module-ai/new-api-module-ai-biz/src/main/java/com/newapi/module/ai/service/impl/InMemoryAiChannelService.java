package com.newapi.module.ai.service.impl;


import com.newapi.module.ai.model.AiChannel;
import com.newapi.module.ai.service.AiChannelService;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 基于内存的AI渠道服务实现
 * 实际应用中会替换为数据库实现
 */
@Slf4j
@Service
public class InMemoryAiChannelService implements AiChannelService {

    private final Map<Long, AiChannel> channelMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    private final Random random = new Random();

    @PostConstruct
    public void init() {
        // 初始化一些默认渠道，实际应用中会从数据库加载
        AiChannel openaiOfficial = new AiChannel()
                .setName("OpenAI Official")
                .setType("OPENAI")
                .setBaseUrl("https://api.magic666.top/v1")
                .setApiKey("sk-asSY2IbdzTEU2MXvQpzrA7ZSdXb3qC5Az3tLyviEgpOFanWZ")
                .setWeight(100)
                .setEnabled(true);
        openaiOfficial.getSupportedModels().add("deepseek-r1-250120");
        openaiOfficial.getSupportedModels().add("gemini-2.0-flash");

        AiChannel openaiProxy = new AiChannel()
                .setName("OpenAI Proxy")
                .setType("OPENAI")
                .setBaseUrl("https://api.magic666.top/v1")
                .setApiKey("sk-asSY2IbdzTEU2MXvQpzrA7ZSdXb3qC5Az3tLyviEgpOFanWZ")
                .setWeight(80)
                .setEnabled(true);
        openaiProxy.getSupportedModels().add("deepseek-r1-250120");

        addChannel(openaiOfficial).block();
        addChannel(openaiProxy).block();
    }

    @Override
    public Flux<AiChannel> getAllEnabledChannels() {
        return Flux.fromIterable(channelMap.values())
                .filter(channel -> channel.getEnabled());
    }

    @Override
    public Mono<AiChannel> getChannelById(Long id) {
        return Mono.justOrEmpty(channelMap.get(id));
    }

    @Override
    public Flux<AiChannel> getEnabledChannelsByType(String type) {
        return Flux.fromIterable(channelMap.values())
                .filter(channel -> channel.getEnabled() && channel.getType().equals(type));
    }

    @Override
    public Flux<AiChannel> getEnabledChannelsByModel(String modelName) {
        return Flux.fromIterable(channelMap.values())
                .filter(channel -> channel.getEnabled() && channel.getSupportedModels().contains(modelName));
    }

    @Override
    public Mono<AiChannel> addChannel(AiChannel channel) {
        Long id = idGenerator.getAndIncrement();
        channel.setId(id);
        channelMap.put(id, channel);
        log.info("添加渠道成功: {}", channel);
        return Mono.just(channel);
    }

    @Override
    public Mono<AiChannel> updateChannel(Long id, AiChannel channel) {
        if (!channelMap.containsKey(id)) {
            return Mono.empty();
        }
        channel.setId(id);
        channelMap.put(id, channel);
        log.info("更新渠道成功: {}", channel);
        return Mono.just(channel);
    }

    @Override
    public Mono<Void> deleteChannel(Long id) {
        channelMap.remove(id);
        log.info("删除渠道成功: id={}", id);
        return Mono.empty();
    }

    @Override
    public Mono<AiChannel> toggleChannelStatus(Long id, Boolean enabled) {
        AiChannel channel = channelMap.get(id);
        if (channel == null) {
            return Mono.empty();
        }
        channel.setEnabled(enabled);
        log.info("更新渠道状态成功: id={}, enabled={}", id, enabled);
        return Mono.just(channel);
    }

    @Override
    public Mono<AiChannel> updateChannelWeight(Long id, Integer weight) {
        AiChannel channel = channelMap.get(id);
        if (channel == null) {
            return Mono.empty();
        }
        channel.setWeight(weight);
        log.info("更新渠道权重成功: id={}, weight={}", id, weight);
        return Mono.just(channel);
    }

    @Override
    public Mono<AiChannel> selectChannelByModelWithWeightedRandom(String modelName) {
        return getEnabledChannelsByModel(modelName)
                .collectList()
                .flatMap(channels -> {
                    if (channels.isEmpty()) {
                        log.warn("没有可用的渠道支持模型: {}", modelName);
                        return Mono.empty();
                    }

                    // 计算总权重
                    int totalWeight = channels.stream()
                            .mapToInt(AiChannel::getWeight)
                            .sum();

                    // 选择一个随机位置
                    int randomPoint = random.nextInt(totalWeight) + 1;

                    // 根据权重选择渠道
                    int currentWeight = 0;
                    AiChannel selectedChannel = channels.get(0); // 默认选第一个

                    for (AiChannel channel : channels) {
                        currentWeight += channel.getWeight();
                        if (randomPoint <= currentWeight) {
                            selectedChannel = channel;
                            break;
                        }
                    }

                    log.info("基于权重选择渠道: model={}, selectedChannel={}", modelName, selectedChannel.getName());
                    return Mono.just(selectedChannel);
                });
    }
} 