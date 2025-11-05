package com.newapi.module.ai.service.streamresponse;

import com.newapi.framework.common.util.servlet.ServletUtils;
import com.newapi.module.ai.controller.admin.usagerecord.vo.UsageRecordSaveReqVO;
import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import com.newapi.module.ai.dal.dataobject.model.ModelDO;
import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import com.newapi.module.ai.model.StreamContext;
import com.newapi.module.ai.model.Usage;
import com.newapi.module.ai.service.aiFee.AiFeeService;
import com.newapi.module.ai.service.usagerecord.UsageRecordService;
import com.newapi.module.ai.util.TokenCalculator;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 流式响应 Service 实现类
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class StreamResponseServiceImpl implements StreamResponseService {

    private final AiFeeService feeService;
    private final TokenCalculator tokenCalculator;
    private final UsageRecordService usageRecordService;

    /**
     * 存储每个 emitter 对应的上下文信息
     */
    private final Map<SseEmitter, StreamContext> contextMap = new ConcurrentHashMap<>();

    @Override
    public SseEmitter createHandler(SseEmitter emitter, Pair<ApiTokenDO, UserGroupDO> tokenPair, ModelDO model,
                                    BigDecimal estimatedCost, int promptTokens, String userName, Long channelId, String channelName) {
        StreamContext context = new StreamContext(tokenPair, model, estimatedCost, promptTokens, userName, channelId, channelName);
        context.setRequestIp(ServletUtils.getClientIP());
        contextMap.put(emitter, context);

        // 添加超时和完成时的清理
        emitter.onTimeout(() -> cleanup(emitter));
        emitter.onCompletion(() -> cleanup(emitter));

        return emitter;
    }

    @Override
    public void handleData(SseEmitter emitter, String data) throws IOException {
        StreamContext context = getContext(emitter);
        if (context == null) {
            return;
        }

        // 追加响应内容
        context.appendResponse(data);

        // 发送数据
        emitter.send(data);
    }

    @SneakyThrows
    @Override
    public void handleError(SseEmitter emitter, Throwable error) {
        log.error("处理流式响应异常", error);
        try {
            StreamContext context = getContext(emitter);
            if (context != null) {
                // 发生异常时回滚预扣费用
                feeService.rollbackPreDeduct(
                        context.getTokenPair().getFirst().getId(),
                        context.getEstimatedCost()
                );
            }
        } finally {
            cleanup(emitter);
            try {
                emitter.completeWithError(error);  // 使用原始异常完成SSE
            } catch (Exception e) {
                log.error("结束SSE连接时发生异常", e);
            }

        }
        throw error;
    }

    @Override
    public void handleComplete(SseEmitter emitter) {
        StreamContext context = getContext(emitter);
        if (context == null) {
            return;
        }

        try {
            // 如果没有使用统计信息，则计算token
            if (context.getUsage().getTotalTokens() == 0) {
                Usage calculatedUsage = tokenCalculator.responseText2Usage(
                        context.getResponseBuilder().toString(),
                        context.getModel().getName(),
                        context.getUsage().getPromptTokens()
                );
                context.getUsage().setCompletionTokens(calculatedUsage.getCompletionTokens());
                context.getUsage().setTotalTokens(calculatedUsage.getTotalTokens());
            }

            // 计算实际费用并扣除
            BigDecimal actualCost = feeService.deductByUsage(context.getTokenPair(), context.getUsage(), context.getModel());

            // 如果预扣费用大于实际费用，退还差额
            if (context.getEstimatedCost().compareTo(actualCost) > 0) {
                feeService.rollbackPreDeduct(
                        context.getTokenPair().getFirst().getId(),
                        context.getEstimatedCost().subtract(actualCost)
                );
            }

            // 创建使用记录
            UsageRecordSaveReqVO usageRecord = new UsageRecordSaveReqVO()
                    .setUserId(context.getTokenPair().getFirst().getUserId())
                    .setUserName(context.getUserName())
                    .setTokenId(context.getTokenPair().getFirst().getId())
                    .setTokenName(context.getTokenPair().getFirst().getName())
                    .setChannelId(context.getChannelId())
                    .setChannelName(context.getChannelName())
                    .setModelId(context.getModel().getId())
                    .setModelName(context.getModel().getName())
                    .setGroupId(context.getTokenPair().getSecond().getId())
                    .setGroupName(context.getTokenPair().getSecond().getName())
                    .setPromptTokens(context.getUsage().getPromptTokens())
                    .setCompletionTokens(context.getUsage().getCompletionTokens())
                    .setTotalTokens(context.getUsage().getTotalTokens())
                    .setCost(actualCost)
                    .setUsedTime(System.currentTimeMillis() - context.getStartTime())
                    .setRequestIp(context.getRequestIp())
                    .setRequestTime(context.getRequestTime())
                    .setOtherInfo(String.format("promptCacheHitTokens: %d, toolCount: %d",
                            context.getUsage().getPromptCacheHitTokens(),
                            context.getUsage().getToolCount()));
            usageRecordService.createUsageRecord(usageRecord);

            emitter.complete();
        } catch (Exception e) {
            log.error("处理完成事件异常", e);
            handleError(emitter, e);
        } finally {
            cleanup(emitter);
        }
    }

    private StreamContext getContext(SseEmitter emitter) {
        return contextMap.get(emitter);
    }

    private void cleanup(SseEmitter emitter) {
        contextMap.remove(emitter);
    }
} 