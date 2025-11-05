package com.newapi.module.ai.service;

import com.newapi.framework.common.exception.util.AiServiceExceptionUtil;
import com.newapi.module.ai.dal.dataobject.channel.ChannelDO;
import com.newapi.module.ai.service.channel.ChannelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 聊天完成服务工厂
 * 根据渠道类型和模型名称选择合适的服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ChatCompletionServiceFactory {

    private final List<ChatCompletionService> services;
    private final ChannelService channelService;

    /**
     * 获取服务类型到服务实现的映射
     */
    private Map<String, ChatCompletionService> getServiceMap() {
        return services.stream()
                .collect(Collectors.toMap(
                        service -> ((AbstractChatCompletionService) service).getServiceType(),
                        Function.identity(),
                        (s1, s2) -> s1 // 如果有重复，保留第一个
                ));
    }

    /**
     * 根据渠道类型获取服务实现
     *
     * @param channelType 渠道类型
     * @return 匹配的服务实现
     * @throws IllegalArgumentException 如果没有找到支持该渠道类型的服务
     */
    public ChatCompletionService getServiceByType(String channelType) {
        ChatCompletionService service = getServiceMap().get(channelType);
        if (service == null) {
            log.error("没有找到支持渠道类型{}的服务实现", channelType);
            throw AiServiceExceptionUtil.exception0(500, "No available channel type: " + channelType);
        }
        return service;
    }

    /**
     * 根据模型名称获取渠道和服务
     * 使用权重随机选择渠道
     *
     * @param modelName 模型名称
     * @return 包含渠道和服务的Mono
     */
    public Mono<ChannelServicePair> getChannelAndServiceForModel(String modelName) {
        return channelService.selectChannelByModelWithWeightedRandom(modelName)
                .flatMap(channel -> {
                    ChatCompletionService service = getServiceByType(channel.getType());
                    return Mono.just(new ChannelServicePair(channel, service));
                })
                .switchIfEmpty(Mono.error(AiServiceExceptionUtil.exception0(500, "No available channel supports model: " + modelName)));
    }

    /**
     * 获取所有可用的服务实现
     *
     * @return 服务实现列表
     */
    public List<ChatCompletionService> getAllServices() {
        return services;
    }

    /**
     * 渠道和服务的配对
     */
    public static class ChannelServicePair {
        private final ChannelDO channel;
        private final ChatCompletionService service;

        public ChannelServicePair(ChannelDO channel, ChatCompletionService service) {
            this.channel = channel;
            this.service = service;
        }

        public ChannelDO getChannel() {
            return channel;
        }

        public ChatCompletionService getService() {
            return service;
        }
    }
} 