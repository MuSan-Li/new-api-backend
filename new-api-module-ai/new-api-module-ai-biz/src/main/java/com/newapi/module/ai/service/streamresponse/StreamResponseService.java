package com.newapi.module.ai.service.streamresponse;

import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import com.newapi.module.ai.dal.dataobject.model.ModelDO;
import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import org.springframework.data.util.Pair;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.math.BigDecimal;

/**
 * 流式响应 Service 接口
 */
public interface StreamResponseService {

    /**
     * 创建响应处理器
     *
     * @param emitter       SSE发射器
     * @param tokenPair     令牌和用户组信息
     * @param model         模型对象
     * @param estimatedCost 预估费用
     * @param promptTokens  提示词token数量
     * @param userName      用户名
     * @param channelId     渠道ID
     * @param channelName   渠道名称
     * @return SSE发射器
     */
    SseEmitter createHandler(SseEmitter emitter, Pair<ApiTokenDO, UserGroupDO> tokenPair, ModelDO model,
                             BigDecimal estimatedCost, int promptTokens, String userName, Long channelId, String channelName);

    /**
     * 处理数据
     *
     * @param emitter SSE发射器
     * @param data    数据
     * @throws IOException IO异常
     */
    void handleData(SseEmitter emitter, String data) throws IOException;

    /**
     * 处理错误
     *
     * @param emitter SSE发射器
     * @param error   错误
     */
    void handleError(SseEmitter emitter, Throwable error);

    /**
     * 处理完成
     *
     * @param emitter SSE发射器
     */
    void handleComplete(SseEmitter emitter);
} 