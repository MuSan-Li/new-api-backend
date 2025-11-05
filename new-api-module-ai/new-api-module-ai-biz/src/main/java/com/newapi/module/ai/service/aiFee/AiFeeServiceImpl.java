package com.newapi.module.ai.service.aiFee;

import com.newapi.module.ai.controller.admin.apitoken.vo.ApiTokenSaveReqVO;
import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import com.newapi.module.ai.dal.dataobject.model.ModelDO;
import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import com.newapi.module.ai.model.Usage;
import com.newapi.module.ai.service.apitoken.ApiTokenService;
import com.newapi.module.ai.service.usergroup.UserGroupService;
import com.newapi.module.ai.service.userquota.UserQuotaService;
import com.alibaba.fastjson.JSON;
import jakarta.annotation.Resource;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

import static com.newapi.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.newapi.module.ai.enums.ErrorCodeConstants.*;

/**
 * AI 计费 Service 实现类
 */
@Service
@Validated
public class AiFeeServiceImpl implements AiFeeService {

    @Resource
    private ApiTokenService apiTokenService;

    @Resource
    private UserQuotaService userQuotaService;

    @Resource
    private UserGroupService userGroupService;

    @Override
    public Pair<ApiTokenDO, UserGroupDO> validateToken(String token, ModelDO model) {
        // 1. 获取令牌信息
        ApiTokenDO apiToken = apiTokenService.getApiTokenByToken(token);
        if (apiToken == null) {
            throw exception(API_TOKEN_NOT_EXISTS);
        }

        // 2. 验证令牌状态
        if (!Integer.valueOf(1).equals(apiToken.getStatus())) {
            throw exception(API_TOKEN_DISABLED);
        }

        // 3. 验证过期时间
        if (apiToken.getExpiresAt() != null && apiToken.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw exception(API_TOKEN_EXPIRED);
        }

        // 4. 验证模型权限
        List<String> allowedModels = JSON.parseArray(apiToken.getAllowedModels(), String.class);
        if (!ObjectUtils.isEmpty(allowedModels) && !allowedModels.contains(model.getName())) {
            throw exception(API_TOKEN_MODEL_NOT_ALLOWED);
        }

        // 5. 验证用户分组权限
        UserGroupDO userGroup = userGroupService.validateUserGroup(apiToken.getUserId(), apiToken.getGroupId());

        return Pair.of(apiToken, userGroup);
    }


    @Transactional
    @Override
    public BigDecimal deductByUsage(Pair<ApiTokenDO, UserGroupDO> pair, Usage usage, ModelDO model) {
        // 1. 获取上下文
        ApiTokenDO apiToken = pair.getFirst();
        UserGroupDO userGroup = pair.getSecond();

        // 2. 计算费用
        BigDecimal cost = calculateCost(model, usage, userGroup.getGroupRate());

        // 3. 更新配额（正数表示增加已使用额度）
        updateQuota(apiToken, userGroup, cost);

        return cost;
    }

    @Override
    @Transactional
    public void rollbackPreDeduct(Long tokenId, BigDecimal amount) {
        // 1. 获取令牌信息
        ApiTokenDO apiToken = apiTokenService.getApiToken(tokenId);
        if (apiToken == null || Integer.valueOf(1).equals(apiToken.getIsUnlimited())) {
            return;
        }

        // 2. 获取用户组信息
        UserGroupDO userGroup = userGroupService.getUserGroup(apiToken.getGroupId());
        if (userGroup == null) {
            return;
        }

        // 3. 更新配额（负数表示减少已使用额度）
        updateQuota(apiToken, userGroup, amount.negate());
    }

    /**
     * 计算费用
     *
     * @param model     模型信息
     * @param usage     使用量统计
     * @param groupRate 分组倍率
     * @return 费用
     */
    private BigDecimal calculateCost(ModelDO model, Usage usage, BigDecimal groupRate) {
        if (model.getBillingType() == 1) { // 按次计费
            return model.getPricePerUnit().multiply(groupRate);
        }

        // 按量计费
        BigDecimal basePrice = new BigDecimal("2"); // 基础价格，比如 $3/1M tokens

        // 计算提示词费用
        BigDecimal promptPrice = basePrice.multiply(model.getModelRate()); // 提示词价格 = 基础价格 * 模型倍率
        BigDecimal promptCost = promptPrice
                .multiply(BigDecimal.valueOf(usage.getPromptTokens()))
                .divide(BigDecimal.valueOf(1_000_000), 6, RoundingMode.HALF_UP);

        // 计算补全费用
        BigDecimal completionPrice = basePrice.multiply(model.getModelRate()).multiply(model.getCompletionRate()); // 补全价格 = 基础价格 * 模型倍率 * 补全倍率
        BigDecimal completionCost = completionPrice
                .multiply(BigDecimal.valueOf(usage.getCompletionTokens()))
                .divide(BigDecimal.valueOf(1_000_000), 6, RoundingMode.HALF_UP);

        // 总费用 = (提示词费用 + 补全费用) * 分组倍率
        return promptCost.add(completionCost).multiply(groupRate);
    }

    /**
     * 更新令牌和用户配额
     *
     * @param apiToken    令牌信息
     * @param userGroupDO 用户组信息
     * @param amount      金额变更数值，正数表示增加已使用额度（消费），负数表示减少已使用额度（退还）
     */
    private void updateQuota(ApiTokenDO apiToken, UserGroupDO userGroupDO, BigDecimal amount) {
        // 1. 验证并更新令牌额度
        if (!Integer.valueOf(1).equals(apiToken.getIsUnlimited())) {
            // 如果是消费，需要检查是否超过限额
            if (amount.compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal remainingQuota = apiToken.getTotalQuota().subtract(apiToken.getUsedQuota());
                if (remainingQuota.compareTo(amount) < 0) {
                    throw exception(API_TOKEN_INSUFFICIENT_QUOTA);
                }
            }
            // 更新已使用额度
            apiToken.setUsedQuota(apiToken.getUsedQuota().add(amount));
            apiTokenService.updateApiToken(ApiTokenSaveReqVO.builder()
                    .id(apiToken.getId())
                    .usedQuota(apiToken.getUsedQuota())
                    .build());
        }

        // 2. 更新用户配额（与令牌使用相同的正负值，因为都是更新已使用额度）
        userQuotaService.updateUserQuota(apiToken.getUserId(), userGroupDO, amount);
    }
} 