package com.newapi.module.ai.service.aiFee;

import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import com.newapi.module.ai.dal.dataobject.model.ModelDO;
import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import com.newapi.module.ai.model.Usage;
import org.springframework.data.util.Pair;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * AI 计费 Service 接口
 */
public interface AiFeeService {

    /**
     * 校验令牌并获取上下文信息
     *
     * @param token 令牌值
     * @param model 模型对象
     * @return 元组(apiToken, userGroup)
     */
    Pair<ApiTokenDO, UserGroupDO> validateToken(String token, ModelDO model);

    /**
     * 按使用量扣费
     *
     * @param pair  元组(apiToken, userGroup)
     * @param usage 使用量统计
     * @param model 模型对象
     * @return 实际扣费金额
     */
    @Transactional
    BigDecimal deductByUsage(Pair<ApiTokenDO, UserGroupDO> pair, Usage usage, ModelDO model);

    /**
     * 回滚预扣费用
     *
     * @param tokenId 令牌ID
     * @param amount  回滚金额
     */
    void rollbackPreDeduct(Long tokenId, BigDecimal amount);
} 