package com.newapi.module.ai.service.chat;

import com.newapi.framework.common.exception.util.ServiceExceptionUtil;
import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import com.newapi.module.ai.dal.dataobject.model.ModelDO;
import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import com.newapi.module.ai.model.ChatCompletionRequest;
import com.newapi.module.ai.model.Usage;
import com.newapi.module.ai.service.ChatCompletionServiceFactory;
import com.newapi.module.ai.service.aiFee.AiFeeService;
import com.newapi.module.ai.service.model.ModelQueryService;
import com.newapi.module.ai.service.streamresponse.StreamResponseService;
import com.newapi.module.ai.util.TokenCalculator;
import com.newapi.module.system.dal.dataobject.user.AdminUserDO;
import com.newapi.module.system.service.user.AdminUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.math.BigDecimal;

import static com.newapi.module.ai.enums.ErrorCodeConstants.MODEL_NOT_EXISTS;
import static com.newapi.module.ai.enums.ErrorCodeConstants.MODEL_PRICE_NOT_EXISTS;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatCompletionServiceImpl implements ChatCompletionService {

    private final ChatCompletionServiceFactory serviceFactory;
    private final AiFeeService feeService;
    private final ModelQueryService modelQueryService;
    private final TokenCalculator tokenCalculator;
    private final StreamResponseService streamResponseService;
    private final AdminUserService adminUserService;

    @Override
    public Object handleChatCompletion(ChatCompletionRequest request, String authorization) {
        log.info("收到聊天完成请求，模型: {}, 流式: {}", request.getModel(), request.getStream());

        // 1. 验证模型是否存在且已配置价格
        ModelDO model = modelQueryService.getModelByName(request.getModel());
        if (model == null || model.getStatus() == 0) {
            throw ServiceExceptionUtil.exception(MODEL_NOT_EXISTS);
        }

        // 2. 验证价格配置
        if (model.getPricePerUnit() == null || model.getModelRate() == null || model.getCompletionRate() == null) {
            throw ServiceExceptionUtil.exception0(MODEL_PRICE_NOT_EXISTS.getCode(), String.format(MODEL_PRICE_NOT_EXISTS.getMsg(), model.getName()));
        }

        // 3. 计算提示词token数量
        int promptTokens = request.getMessages().stream()
                .mapToInt(msg -> tokenCalculator.countTextToken(String.valueOf(msg.getContent()), model.getName()))
                .sum();

        // 4. 从请求属性中获取token
        String token = authorization.substring(7);
        //校验令牌
        Pair<ApiTokenDO, UserGroupDO> apiTokenDOUserGroupDOPair = feeService.validateToken(token, model);

        AdminUserDO user = adminUserService.getUser(apiTokenDOUserGroupDOPair.getFirst().getUserId());

        // 创建 Usage 对象用于预扣费
        Usage preDeductUsage = new Usage();
        preDeductUsage.setPromptTokens(500);
        preDeductUsage.setCompletionTokens(500); // 默认预估 500 tokens
        preDeductUsage.setTotalTokens(1000);
        //预扣款
        BigDecimal estimatedCost = feeService.deductByUsage(apiTokenDOUserGroupDOPair, preDeductUsage, model);

        try {
            // 5. 处理聊天请求
            if (request.getStream()) {
                // 流式响应
                SseEmitter emitter = new SseEmitter();

                // 处理流式响应
                serviceFactory.getChannelAndServiceForModel(model.getName())
                        .flatMapMany(pair -> {
                            log.info("选择渠道(流式): {}, 类型: {}", pair.getChannel().getName(), pair.getChannel().getType());

                            // 创建响应处理器
                            streamResponseService.createHandler(emitter, apiTokenDOUserGroupDOPair, model,
                                    estimatedCost, promptTokens, user.getNickname(),
                                    pair.getChannel().getId(), pair.getChannel().getName());

                            return pair.getService().chatCompletionStream(pair.getChannel(), request);
                        })
                        .subscribe(
                                data -> {
                                    try {
                                        streamResponseService.handleData(emitter, data);
                                    } catch (IOException e) {
                                        throw new RuntimeException(e);
                                    }
                                },
                                error -> streamResponseService.handleError(emitter, error),
                                () -> streamResponseService.handleComplete(emitter)
                        );

                return emitter;
            } else {
                // 非流式响应
                return serviceFactory.getChannelAndServiceForModel(model.getName())
                        .flatMap(pair -> {
                            log.info("选择渠道(非流式): {}, 类型: {}", pair.getChannel().getName(), pair.getChannel().getType());
                            return pair.getService().chatCompletion(pair.getChannel(), request);
                        });
            }
        } catch (Exception e) {
            log.error("处理聊天请求异常", e);
            // 发生异常时回滚预扣费用
            feeService.rollbackPreDeduct(apiTokenDOUserGroupDOPair.getFirst().getId(), estimatedCost);
            throw e;
        }
    }
} 