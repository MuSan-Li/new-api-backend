package com.newapi.module.ai.service.usergroup;

import com.newapi.framework.common.exception.ServiceException;
import com.newapi.framework.common.pojo.PageResult;
import com.newapi.module.ai.controller.admin.usergroup.vo.UserGroupPageReqVO;
import com.newapi.module.ai.controller.admin.usergroup.vo.UserGroupSaveReqVO;
import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import jakarta.validation.Valid;

/**
 * 用户分组 Service 接口
 *
 * @author 芋道源码
 */
public interface UserGroupService {

    /**
     * 创建用户分组
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createUserGroup(@Valid UserGroupSaveReqVO createReqVO);

    /**
     * 更新用户分组
     *
     * @param updateReqVO 更新信息
     */
    void updateUserGroup(@Valid UserGroupSaveReqVO updateReqVO);

    /**
     * 删除用户分组
     *
     * @param id 编号
     */
    void deleteUserGroup(Long id);

    /**
     * 获得用户分组
     *
     * @param id 编号
     * @return 用户分组
     */
    UserGroupDO getUserGroup(Long id);

    /**
     * 获得用户分组分页
     *
     * @param pageReqVO 分页查询
     * @return 用户分组分页
     */
    PageResult<UserGroupDO> getUserGroupPage(UserGroupPageReqVO pageReqVO);

    /**
     * 验证用户分组权限
     *
     * @param userId  用户ID
     * @param groupId 分组ID
     * @return 用户分组信息
     * @throws ServiceException 当用户无权限使用该分组时
     */
    UserGroupDO validateUserGroup(Long userId, Long groupId);

}