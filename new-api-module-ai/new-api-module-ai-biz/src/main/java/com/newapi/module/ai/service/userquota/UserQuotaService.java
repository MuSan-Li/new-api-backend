package com.newapi.module.ai.service.userquota;

import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import com.newapi.module.system.dal.dataobject.user.AdminUserDO;

import java.math.BigDecimal;

/**
 * 用户配额 Service 接口
 */
public interface UserQuotaService {

    /**
     * 获取用户信息
     *
     * @param userId 用户编号
     * @return 用户信息
     */
    AdminUserDO getUser(Long userId);

    /**
     * 更新用户配额
     *
     * @param userId      用户编号
     * @param userGroupDO 分组
     * @param amount      金额变更数值，正数为增加，负数为扣减
     */
    void updateUserQuota(Long userId, UserGroupDO userGroupDO, BigDecimal amount);


}