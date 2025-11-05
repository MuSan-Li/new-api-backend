package com.newapi.module.ai.dal.mysql.usergroup;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.mybatis.core.mapper.BaseMapperX;
import com.newapi.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.newapi.module.ai.controller.admin.usergroup.vo.UserGroupPageReqVO;
import com.newapi.module.ai.dal.dataobject.usergroup.UserGroupDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户分组 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface UserGroupMapper extends BaseMapperX<UserGroupDO> {

    default PageResult<UserGroupDO> selectPage(UserGroupPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<UserGroupDO>()
                .likeIfPresent(UserGroupDO::getName, reqVO.getName())
                .eqIfPresent(UserGroupDO::getGroupRate, reqVO.getGroupRate())
                .eqIfPresent(UserGroupDO::getIsSelfSelectable, reqVO.getIsSelfSelectable())
                .eqIfPresent(UserGroupDO::getStatus, reqVO.getStatus())
                .eqIfPresent(UserGroupDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(UserGroupDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(UserGroupDO::getId));
    }

}