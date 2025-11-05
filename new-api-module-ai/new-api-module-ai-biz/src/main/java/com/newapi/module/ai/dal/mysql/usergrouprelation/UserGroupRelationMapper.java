package com.newapi.module.ai.dal.mysql.usergrouprelation;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.mybatis.core.mapper.BaseMapperX;
import com.newapi.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.newapi.module.ai.controller.admin.usergrouprelation.vo.UserGroupRelationPageReqVO;
import com.newapi.module.ai.dal.dataobject.usergrouprelation.UserGroupRelationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户分组关联 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface UserGroupRelationMapper extends BaseMapperX<UserGroupRelationDO> {

    default PageResult<UserGroupRelationDO> selectPage(UserGroupRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<UserGroupRelationDO>()
                .eqIfPresent(UserGroupRelationDO::getUserId, reqVO.getUserId())
                .eqIfPresent(UserGroupRelationDO::getGroupId, reqVO.getGroupId())
                .betweenIfPresent(UserGroupRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(UserGroupRelationDO::getId));
    }

}