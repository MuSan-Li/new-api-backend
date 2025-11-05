package com.newapi.module.ai.controller.app;

import com.newapi.module.ai.model.AiChannel;
import com.newapi.module.ai.model.ChatCompletionRequest;
import com.newapi.module.ai.service.AiChannelService;
import com.newapi.module.ai.service.chat.ChatCompletionService;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/ai/v1")
@RequiredArgsConstructor
public class AppChatCompletionController {
    private final AiChannelService channelService;

    private final ChatCompletionService chatCompletionService;

    @PostMapping("/chat/completions")
    @PermitAll
    public Object chatCompletions(
            @RequestBody ChatCompletionRequest request,
            @RequestHeader("Authorization") String authorization,
            HttpServletResponse response
    ) {
        if (request.getStream()) {
            response.setContentType(MediaType.TEXT_EVENT_STREAM_VALUE);
            response.setCharacterEncoding("UTF-8");
        }
        return chatCompletionService.handleChatCompletion(request, authorization);
    }


    /**
     * 获取所有支持的模型
     */
    @GetMapping("/models")
    public Mono<Map<String, Object>> listModels() {
        return channelService.getAllEnabledChannels()
                .collectList()
                .map(channels -> {
                    Map<String, Object> result = new HashMap<>();

                    // 按渠道分组模型
                    Map<String, Set<String>> modelsByChannel = channels.stream()
                            .collect(Collectors.toMap(
                                    AiChannel::getName,
                                    AiChannel::getSupportedModels
                            ));
                    result.put("channels", modelsByChannel);

                    // 所有可用的模型列表（去重）
                    List<String> allModels = channels.stream()
                            .flatMap(channel -> channel.getSupportedModels().stream())
                            .distinct()
                            .collect(Collectors.toList());
                    result.put("models", allModels);

                    return result;
                });
    }
} 