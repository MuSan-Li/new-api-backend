package com.newapi.module.ai.dal.mysql.modelgroupaccess;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.mybatis.core.mapper.BaseMapperX;
import com.newapi.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.newapi.module.ai.controller.admin.modelgroupaccess.vo.ModelGroupAccessPageReqVO;
import com.newapi.module.ai.dal.dataobject.modelgroupaccess.ModelGroupAccessDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 模型分组访问权限 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface ModelGroupAccessMapper extends BaseMapperX<ModelGroupAccessDO> {

    default PageResult<ModelGroupAccessDO> selectPage(ModelGroupAccessPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ModelGroupAccessDO>()
                .eqIfPresent(ModelGroupAccessDO::getModelId, reqVO.getModelId())
                .eqIfPresent(ModelGroupAccessDO::getGroupId, reqVO.getGroupId())
                .betweenIfPresent(ModelGroupAccessDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ModelGroupAccessDO::getId));
    }

}