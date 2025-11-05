package com.newapi.module.ai.dal.mysql.model;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.mybatis.core.mapper.BaseMapperX;
import com.newapi.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.newapi.module.ai.controller.admin.model.vo.ModelPageReqVO;
import com.newapi.module.ai.dal.dataobject.model.ModelDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 模型 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface ModelMapper extends BaseMapperX<ModelDO> {

    default PageResult<ModelDO> selectPage(ModelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ModelDO>()
                .likeIfPresent(ModelDO::getName, reqVO.getName())
                .eqIfPresent(ModelDO::getModelKey, reqVO.getModelKey())
                .eqIfPresent(ModelDO::getBillingType, reqVO.getBillingType())
                .eqIfPresent(ModelDO::getPricePerUnit, reqVO.getPricePerUnit())
                .eqIfPresent(ModelDO::getModelRate, reqVO.getModelRate())
                .eqIfPresent(ModelDO::getCompletionRate, reqVO.getCompletionRate())
                .eqIfPresent(ModelDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ModelDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ModelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ModelDO::getId));
    }

}