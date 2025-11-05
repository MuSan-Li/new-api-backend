package com.newapi.module.ai.model;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Map;

@Data
@Accessors(chain = true)
public class ChatMessage {
    private String role;

    private Object content;

    private String name;

    private Map<String, Object> functionCall;
} 