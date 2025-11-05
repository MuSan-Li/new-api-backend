package com.newapi.module.ai.model;

import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import com.newapi.module.ai.dal.dataobject.model.ModelDO;
import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.util.Pair;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StreamContext {
    private Pair<ApiTokenDO, UserGroupDO> tokenPair;
    private ModelDO model;
    private BigDecimal estimatedCost;
    private Usage usage;
    private StringBuilder responseBuilder;

    /**
     * 请求开始时间
     */
    private long startTime;

    /**
     * 请求IP
     */
    private String requestIp;

    /**
     * 请求时间
     */
    private LocalDateTime requestTime;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 渠道ID
     */
    private Long channelId;

    /**
     * 渠道名称
     */
    private String channelName;

    public StreamContext(Pair<ApiTokenDO, UserGroupDO> tokenPair, ModelDO model, BigDecimal estimatedCost, int promptTokens,
                         String userName, Long channelId, String channelName) {
        this.tokenPair = tokenPair;
        this.model = model;
        this.estimatedCost = estimatedCost;
        this.usage = new Usage();
        this.usage.setPromptTokens(promptTokens);
        this.responseBuilder = new StringBuilder();
        this.startTime = System.currentTimeMillis();
        this.requestTime = LocalDateTime.now();
        this.userName = userName;
        this.channelId = channelId;
        this.channelName = channelName;
    }

    public void appendResponse(String content) {
        responseBuilder.append(content);
    }
}