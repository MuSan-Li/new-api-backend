package com.newapi.module.ai.service.userquota;

import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import com.newapi.module.ai.service.usergroup.UserGroupService;
import com.newapi.module.system.dal.dataobject.user.AdminUserDO;
import com.newapi.module.system.service.user.AdminUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;

import static com.newapi.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.newapi.module.ai.enums.ErrorCodeConstants.*;
import static com.newapi.module.system.enums.ErrorCodeConstants.USER_NOT_EXISTS;

/**
 * 用户配额 Service 实现类
 */
@Service
@Validated
public class UserQuotaServiceImpl implements UserQuotaService {

    @Resource
    private AdminUserService adminUserService;

    @Resource
    private UserGroupService userGroupService;

    @Override
    public AdminUserDO getUser(Long userId) {
        // 获取用户信息
        AdminUserDO user = adminUserService.getUser(userId);
        if (user == null) {
            throw exception(USER_NOT_EXISTS);
        }
        return user;
    }

    @Override
    @Transactional
    public void updateUserQuota(Long userId, UserGroupDO userGroupDO, BigDecimal amount) {

        // 2. 根据分组倍率计算实际金额
        BigDecimal actualAmount = amount.multiply(userGroupDO.getGroupRate());

        // 3. 获取用户信息
        AdminUserDO user = adminUserService.getUser(userId);
        if (user == null) {
            throw exception(USER_NOT_EXISTS);
        }

        // 4. 如果是扣减配额，检查配额是否足够
        if (actualAmount.compareTo(BigDecimal.ZERO) < 0) {
            BigDecimal remainingQuota = user.getTotalQuota().subtract(user.getUsedQuota());
            if (remainingQuota.compareTo(actualAmount.abs()) < 0) {
                throw exception(USER_QUOTA_INSUFFICIENT);
            }
        }

        // 5. 更新用户已使用配额
        user.setUsedQuota(user.getUsedQuota().add(actualAmount));
        adminUserService.updateUser(user);
    }
} 