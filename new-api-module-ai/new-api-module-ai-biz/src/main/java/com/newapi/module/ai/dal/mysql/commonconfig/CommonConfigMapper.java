package com.newapi.module.ai.dal.mysql.commonconfig;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.mybatis.core.mapper.BaseMapperX;
import com.newapi.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.newapi.module.ai.controller.admin.commonconfig.vo.CommonConfigPageReqVO;
import com.newapi.module.ai.dal.dataobject.commonconfig.CommonConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 参数配置 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface CommonConfigMapper extends BaseMapperX<CommonConfigDO> {

    default PageResult<CommonConfigDO> selectPage(CommonConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CommonConfigDO>()
                .eqIfPresent(CommonConfigDO::getCategory, reqVO.getCategory())
                .likeIfPresent(CommonConfigDO::getCategoryName, reqVO.getCategoryName())
                .eqIfPresent(CommonConfigDO::getType, reqVO.getType())
                .likeIfPresent(CommonConfigDO::getName, reqVO.getName())
                .eqIfPresent(CommonConfigDO::getConfigKey, reqVO.getConfigKey())
                .eqIfPresent(CommonConfigDO::getValue, reqVO.getValue())
                .eqIfPresent(CommonConfigDO::getVisible, reqVO.getVisible())
                .eqIfPresent(CommonConfigDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(CommonConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CommonConfigDO::getId));
    }

}