package com.newapi.module.ai.dal.mysql.apitoken;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.mybatis.core.mapper.BaseMapperX;
import com.newapi.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.newapi.module.ai.controller.admin.apitoken.vo.ApiTokenPageReqVO;
import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * API令牌 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface ApiTokenMapper extends BaseMapperX<ApiTokenDO> {

    default PageResult<ApiTokenDO> selectPage(ApiTokenPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ApiTokenDO>()
                .eqIfPresent(ApiTokenDO::getUserId, reqVO.getUserId())
                .eqIfPresent(ApiTokenDO::getToken, reqVO.getToken())
                .likeIfPresent(ApiTokenDO::getName, reqVO.getName())
                .eqIfPresent(ApiTokenDO::getGroupId, reqVO.getGroupId())
                .eqIfPresent(ApiTokenDO::getAllowedModels, reqVO.getAllowedModels())
                .eqIfPresent(ApiTokenDO::getExpiresAt, reqVO.getExpiresAt())
                .eqIfPresent(ApiTokenDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(ApiTokenDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ApiTokenDO::getQuotaLimit, reqVO.getQuotaLimit())
                .eqIfPresent(ApiTokenDO::getIsUnlimited, reqVO.getIsUnlimited())
                .eqIfPresent(ApiTokenDO::getUsedQuota, reqVO.getUsedQuota())
                .eqIfPresent(ApiTokenDO::getTotalQuota, reqVO.getTotalQuota())
                .orderByDesc(ApiTokenDO::getId));
    }

}