package com.newapi.module.ai.dal.mysql.channel;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.mybatis.core.mapper.BaseMapperX;
import com.newapi.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.newapi.module.ai.controller.admin.channel.vo.ChannelPageReqVO;
import com.newapi.module.ai.dal.dataobject.channel.ChannelDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 渠道 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface ChannelMapper extends BaseMapperX<ChannelDO> {

    default PageResult<ChannelDO> selectPage(ChannelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ChannelDO>()
                .eqIfPresent(ChannelDO::getType, reqVO.getType())
                .eqIfPresent(ChannelDO::getApiKey, reqVO.getApiKey())
                .eqIfPresent(ChannelDO::getOpenAiOrganization, reqVO.getOpenAiOrganization())
                .eqIfPresent(ChannelDO::getStatus, reqVO.getStatus())
                .likeIfPresent(ChannelDO::getName, reqVO.getName())
                .eqIfPresent(ChannelDO::getWeight, reqVO.getWeight())
                .betweenIfPresent(ChannelDO::getTestTime, reqVO.getTestTime())
                .betweenIfPresent(ChannelDO::getResponseTime, reqVO.getResponseTime())
                .eqIfPresent(ChannelDO::getBaseUrl, reqVO.getBaseUrl())
                .eqIfPresent(ChannelDO::getOther, reqVO.getOther())
                .eqIfPresent(ChannelDO::getBalance, reqVO.getBalance())
                .betweenIfPresent(ChannelDO::getBalanceUpdatedTime, reqVO.getBalanceUpdatedTime())
                .eqIfPresent(ChannelDO::getModels, reqVO.getModels())
                .eqIfPresent(ChannelDO::getChannelGroup, reqVO.getChannelGroup())
                .eqIfPresent(ChannelDO::getUsedQuota, reqVO.getUsedQuota())
                .eqIfPresent(ChannelDO::getModelMapping, reqVO.getModelMapping())
                .eqIfPresent(ChannelDO::getStatusCodeMapping, reqVO.getStatusCodeMapping())
                .eqIfPresent(ChannelDO::getPriority, reqVO.getPriority())
                .eqIfPresent(ChannelDO::getAutoBan, reqVO.getAutoBan())
                .eqIfPresent(ChannelDO::getOtherInfo, reqVO.getOtherInfo())
                .eqIfPresent(ChannelDO::getTag, reqVO.getTag())
                .eqIfPresent(ChannelDO::getSetting, reqVO.getSetting())
                .eqIfPresent(ChannelDO::getParamOverride, reqVO.getParamOverride())
                .betweenIfPresent(ChannelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ChannelDO::getId));
    }

}