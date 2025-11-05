package com.newapi.module.ai.service.usergrouprelation;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.module.ai.controller.admin.usergrouprelation.vo.UserGroupRelationPageReqVO;
import com.newapi.module.ai.controller.admin.usergrouprelation.vo.UserGroupRelationSaveReqVO;
import com.newapi.module.ai.dal.dataobject.usergrouprelation.UserGroupRelationDO;
import jakarta.validation.Valid;

/**
 * 用户分组关联 Service 接口
 *
 * @author 芋道源码
 */
public interface UserGroupRelationService {

    /**
     * 创建用户分组关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createUserGroupRelation(@Valid UserGroupRelationSaveReqVO createReqVO);

    /**
     * 更新用户分组关联
     *
     * @param updateReqVO 更新信息
     */
    void updateUserGroupRelation(@Valid UserGroupRelationSaveReqVO updateReqVO);

    /**
     * 删除用户分组关联
     *
     * @param id 编号
     */
    void deleteUserGroupRelation(Long id);

    /**
     * 获得用户分组关联
     *
     * @param id 编号
     * @return 用户分组关联
     */
    UserGroupRelationDO getUserGroupRelation(Long id);

    /**
     * 获取用户和分组的关联关系
     *
     * @param userId  用户ID
     * @param groupId 分组ID
     * @return 关联关系
     */
    UserGroupRelationDO getUserGroupRelation(Long userId, Long groupId);

    /**
     * 获得用户分组关联分页
     *
     * @param pageReqVO 分页查询
     * @return 用户分组关联分页
     */
    PageResult<UserGroupRelationDO> getUserGroupRelationPage(UserGroupRelationPageReqVO pageReqVO);

}