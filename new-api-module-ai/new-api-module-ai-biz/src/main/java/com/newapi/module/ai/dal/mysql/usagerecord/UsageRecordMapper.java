package com.newapi.module.ai.dal.mysql.usagerecord;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.mybatis.core.mapper.BaseMapperX;
import com.newapi.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.newapi.module.ai.controller.admin.usagerecord.vo.UsageRecordPageReqVO;
import com.newapi.module.ai.dal.dataobject.usagerecord.UsageRecordDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 使用日志 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface UsageRecordMapper extends BaseMapperX<UsageRecordDO> {

    default PageResult<UsageRecordDO> selectPage(UsageRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<UsageRecordDO>()
                .eqIfPresent(UsageRecordDO::getUserId, reqVO.getUserId())
                .likeIfPresent(UsageRecordDO::getUserName, reqVO.getUserName())
                .eqIfPresent(UsageRecordDO::getTokenId, reqVO.getTokenId())
                .likeIfPresent(UsageRecordDO::getTokenName, reqVO.getTokenName())
                .eqIfPresent(UsageRecordDO::getChannelId, reqVO.getChannelId())
                .likeIfPresent(UsageRecordDO::getChannelName, reqVO.getChannelName())
                .eqIfPresent(UsageRecordDO::getModelId, reqVO.getModelId())
                .likeIfPresent(UsageRecordDO::getModelName, reqVO.getModelName())
                .eqIfPresent(UsageRecordDO::getGroupId, reqVO.getGroupId())
                .likeIfPresent(UsageRecordDO::getGroupName, reqVO.getGroupName())
                .eqIfPresent(UsageRecordDO::getPromptTokens, reqVO.getPromptTokens())
                .eqIfPresent(UsageRecordDO::getCompletionTokens, reqVO.getCompletionTokens())
                .eqIfPresent(UsageRecordDO::getTotalTokens, reqVO.getTotalTokens())
                .eqIfPresent(UsageRecordDO::getCost, reqVO.getCost())
                .betweenIfPresent(UsageRecordDO::getUsedTime, reqVO.getUsedTime())
                .eqIfPresent(UsageRecordDO::getRequestIp, reqVO.getRequestIp())
                .betweenIfPresent(UsageRecordDO::getRequestTime, reqVO.getRequestTime())
                .eqIfPresent(UsageRecordDO::getOtherInfo, reqVO.getOtherInfo())
                .betweenIfPresent(UsageRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(UsageRecordDO::getId));
    }

}