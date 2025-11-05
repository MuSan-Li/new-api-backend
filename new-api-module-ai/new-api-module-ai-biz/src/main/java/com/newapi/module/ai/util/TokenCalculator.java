package com.newapi.module.ai.util;

import com.newapi.module.ai.model.Usage;
import com.knuddels.jtokkit.Encodings;
import com.knuddels.jtokkit.api.Encoding;
import com.knuddels.jtokkit.api.EncodingRegistry;
import com.knuddels.jtokkit.api.ModelType;
import org.springframework.stereotype.Component;

/**
 * Token 计算工具类
 */
@Component
public class TokenCalculator {
    private final EncodingRegistry registry;

    public TokenCalculator() {
        this.registry = Encodings.newDefaultEncodingRegistry();
    }

    /**
     * 计算文本的 token 数量
     *
     * @param text      文本内容
     * @param modelName 模型名称
     * @return token 数量
     */
    public int countTextToken(String text, String modelName) {
        ModelType modelType = getModelType(modelName);
        Encoding enc = registry.getEncodingForModel(modelType);
        return enc.encode(text).size();
    }

    /**
     * 根据响应文本计算使用统计
     *
     * @param responseText 响应文本
     * @param modelName    模型名称
     * @param promptTokens 提示词token数量
     * @return 使用统计信息
     */
    public Usage responseText2Usage(String responseText, String modelName, int promptTokens) {
        Usage usage = new Usage();
        usage.setPromptTokens(promptTokens);

        int completionTokens = countTextToken(responseText, modelName);
        usage.setCompletionTokens(completionTokens);
        usage.setTotalTokens(promptTokens + completionTokens);

        return usage;
    }

    /**
     * 获取模型类型
     */
    private ModelType getModelType(String modelName) {
        // 根据模型名称返回对应的 ModelType
        // 这里需要根据实际支持的模型进行映射
        return ModelType.GPT_4; // 默认返回 GPT-4
    }
} 