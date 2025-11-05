package com.newapi.module.ai.service.usergrouprelation;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.newapi.module.ai.controller.admin.usergrouprelation.vo.UserGroupRelationPageReqVO;
import com.newapi.module.ai.controller.admin.usergrouprelation.vo.UserGroupRelationSaveReqVO;
import com.newapi.module.ai.dal.dataobject.usergrouprelation.UserGroupRelationDO;
import com.newapi.module.ai.dal.mysql.usergrouprelation.UserGroupRelationMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.newapi.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.newapi.module.ai.enums.ErrorCodeConstants.*;

/**
 * 用户分组关联 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class UserGroupRelationServiceImpl implements UserGroupRelationService {

    @Resource
    private UserGroupRelationMapper userGroupRelationMapper;

    @Override
    public Long createUserGroupRelation(UserGroupRelationSaveReqVO createReqVO) {
        // 插入
        UserGroupRelationDO userGroupRelation = BeanUtils.toBean(createReqVO, UserGroupRelationDO.class);
        userGroupRelationMapper.insert(userGroupRelation);
        // 返回
        return userGroupRelation.getId();
    }

    @Override
    public void updateUserGroupRelation(UserGroupRelationSaveReqVO updateReqVO) {
        // 校验存在
        validateUserGroupRelationExists(updateReqVO.getId());
        // 更新
        UserGroupRelationDO updateObj = BeanUtils.toBean(updateReqVO, UserGroupRelationDO.class);
        userGroupRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteUserGroupRelation(Long id) {
        // 校验存在
        validateUserGroupRelationExists(id);
        // 删除
        userGroupRelationMapper.deleteById(id);
    }

    @Override
    public UserGroupRelationDO getUserGroupRelation(Long id) {
        return userGroupRelationMapper.selectById(id);
    }

    private void validateUserGroupRelationExists(Long id) {
        if (userGroupRelationMapper.selectById(id) == null) {
            throw exception(USER_GROUP_RELATION_NOT_EXISTS);
        }
    }

    @Override
    public UserGroupRelationDO getUserGroupRelation(Long userId, Long groupId) {
        return userGroupRelationMapper.selectOne(new LambdaQueryWrapperX<UserGroupRelationDO>()
                .eq(UserGroupRelationDO::getUserId, userId)
                .eq(UserGroupRelationDO::getGroupId, groupId));
    }

    @Override
    public PageResult<UserGroupRelationDO> getUserGroupRelationPage(UserGroupRelationPageReqVO pageReqVO) {
        return userGroupRelationMapper.selectPage(pageReqVO);
    }

}