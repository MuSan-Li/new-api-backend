package com.newapi.module.ai.service.usergroup;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.module.ai.controller.admin.usergroup.vo.UserGroupPageReqVO;
import com.newapi.module.ai.controller.admin.usergroup.vo.UserGroupSaveReqVO;
import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import com.newapi.module.ai.dal.dataobject.usergrouprelation.UserGroupRelationDO;
import com.newapi.module.ai.dal.mysql.usergroup.UserGroupMapper;
import com.newapi.module.ai.service.usergrouprelation.UserGroupRelationService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.newapi.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.newapi.module.ai.enums.ErrorCodeConstants.*;

/**
 * 用户分组 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class UserGroupServiceImpl implements UserGroupService {

    @Resource
    private UserGroupMapper userGroupMapper;

    @Resource
    private UserGroupRelationService userGroupRelationService;

    @Override
    public Long createUserGroup(UserGroupSaveReqVO createReqVO) {
        // 插入
        UserGroupDO userGroup = BeanUtils.toBean(createReqVO, UserGroupDO.class);
        userGroupMapper.insert(userGroup);
        // 返回
        return userGroup.getId();
    }

    @Override
    public void updateUserGroup(UserGroupSaveReqVO updateReqVO) {
        // 校验存在
        validateUserGroupExists(updateReqVO.getId());
        // 更新
        UserGroupDO updateObj = BeanUtils.toBean(updateReqVO, UserGroupDO.class);
        userGroupMapper.updateById(updateObj);
    }

    @Override
    public void deleteUserGroup(Long id) {
        // 校验存在
        validateUserGroupExists(id);
        // 删除
        userGroupMapper.deleteById(id);
    }

    private void validateUserGroupExists(Long id) {
        if (userGroupMapper.selectById(id) == null) {
            throw exception(USER_GROUP_NOT_EXISTS);
        }
    }

    @Override
    public UserGroupDO getUserGroup(Long id) {
        return userGroupMapper.selectById(id);
    }

    @Override
    public PageResult<UserGroupDO> getUserGroupPage(UserGroupPageReqVO pageReqVO) {
        return userGroupMapper.selectPage(pageReqVO);
    }

    @Override
    public UserGroupDO validateUserGroup(Long userId, Long groupId) {
        // 1. 获取分组信息
        UserGroupDO userGroup = userGroupMapper.selectById(groupId);
        if (userGroup == null) {
            throw exception(USER_GROUP_NOT_EXISTS);
        }

        // 2. 检查分组状态
        if (!Integer.valueOf(1).equals(userGroup.getStatus())) {
            throw exception(USER_GROUP_DISABLED);
        }

        // 3. 检查用户是否有权限使用该分组
        // 先判断分组是否允许选择
        if (Integer.parseInt("1") == userGroup.getIsSelfSelectable()) {
            return userGroup;
        }

        // 如果不允许选择，则检查是否是用户绑定的分组
        UserGroupRelationDO relation = userGroupRelationService.getUserGroupRelation(userId, groupId);
        if (relation == null) {
            throw exception(USER_GROUP_NOT_ALLOWED);
        }

        return userGroup;
    }

}