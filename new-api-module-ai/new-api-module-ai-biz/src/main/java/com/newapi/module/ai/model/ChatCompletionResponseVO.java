package com.newapi.module.ai.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
@ToString(callSuper = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class) // 添加此注解，全局应用下划线命名策略
public class ChatCompletionResponseVO {

    private String id;

    private String object;

    private String serviceTier;

    private Long created;

    private String model;

    private List<Choice> choices;

    private Usage usage;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ToolCall(@JsonProperty("id") String id, @JsonProperty("type") String type,
                           @JsonProperty("function") ChatCompletionFunction function) {
    }

    /**
     * The function definition.
     *
     * @param name      The name of the function.
     * @param arguments The arguments that the model expects you to pass to the function.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ChatCompletionFunction(@JsonProperty("name") String name,
                                         @JsonProperty("arguments") String arguments) {
    }

    @Data
    @ToString(callSuper = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Choice {
        private Integer index;

        private Message message;

        private String finishReason;

        private Message delta;
    }

    @Data
    @ToString(callSuper = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class Message {
        private String role;

        private Object content;

        private String reasoningContent;

        private String toolCallId;
        private List<ToolCall> toolCalls;
    }

    @Data
    @ToString(callSuper = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class Usage {
        private Integer promptTokens;

        private Integer completionTokens;

        private Integer totalTokens;
    }


}