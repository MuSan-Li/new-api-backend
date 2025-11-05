package com.newapi.module.ai.model;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class ChatCompletionRequest {
    private String model;
    private List<ChatMessage> messages;
    private Float temperature;
    private Integer maxTokens;
    private Boolean stream;
    private List<String> stop;
    private Float presencePenalty;
    private Float frequencyPenalty;
    private String user;
} 