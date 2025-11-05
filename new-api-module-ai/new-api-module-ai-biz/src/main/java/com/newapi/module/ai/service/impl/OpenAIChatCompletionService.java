package com.newapi.module.ai.service.impl;

import cn.hutool.json.JSONUtil;
import com.newapi.module.ai.model.ChatCompletionRequest;
import com.newapi.module.ai.model.ChatCompletionResponseVO;
import com.newapi.module.ai.service.AbstractChatCompletionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * OpenAI聊天完成服务实现
 */
@Slf4j
@Service
public class OpenAIChatCompletionService extends AbstractChatCompletionService {

    private static final String SERVICE_TYPE = "OpenAI";

    private ChatCompletionResponseVO temp;

    public OpenAIChatCompletionService(WebClient.Builder webClientBuilder) {
        super(webClientBuilder, SERVICE_TYPE);
    }

    @Override
    protected String getChatCompletionEndpoint() {
        return "/v1/chat/completions";
    }

    @Override
    protected String getChatCompletionStreamEndpoint() {
        return "/v1/chat/completions"; // OpenAI使用同一个端点，通过stream参数区分
    }

    @Override
    protected String getListModelsEndpoint() {
        return "/v1/models";
    }

    @Override
    protected ChatCompletionRequest convertRequest(ChatCompletionRequest request) {
        // OpenAI不需要转换请求格式，直接返回原请求
        return request;
    }

    @Override
    protected ChatCompletionResponseVO convertResponse(String data) {
        log.info("接收到的数据为：【{}】", data);

        return JSONUtil.toBean(data, ChatCompletionResponseVO.class);
    }
}