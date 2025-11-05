package com.newapi.module.ai.service.chat;

import com.newapi.module.ai.model.ChatCompletionRequest;

public interface ChatCompletionService {

    /**
     * 处理聊天完成请求
     *
     * @param request       聊天请求
     * @param authorization 授权令牌
     * @return 响应结果
     */
    Object handleChatCompletion(ChatCompletionRequest request, String authorization);
} 