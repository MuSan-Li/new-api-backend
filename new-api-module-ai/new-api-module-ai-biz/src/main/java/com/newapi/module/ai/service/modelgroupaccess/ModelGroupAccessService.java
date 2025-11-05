package com.newapi.module.ai.service.modelgroupaccess;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.module.ai.controller.admin.modelgroupaccess.vo.ModelGroupAccessPageReqVO;
import com.newapi.module.ai.controller.admin.modelgroupaccess.vo.ModelGroupAccessSaveReqVO;
import com.newapi.module.ai.dal.dataobject.modelgroupaccess.ModelGroupAccessDO;
import jakarta.validation.Valid;

/**
 * 模型分组访问权限 Service 接口
 *
 * @author 芋道源码
 */
public interface ModelGroupAccessService {

    /**
     * 创建模型分组访问权限
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createModelGroupAccess(@Valid ModelGroupAccessSaveReqVO createReqVO);

    /**
     * 更新模型分组访问权限
     *
     * @param updateReqVO 更新信息
     */
    void updateModelGroupAccess(@Valid ModelGroupAccessSaveReqVO updateReqVO);

    /**
     * 删除模型分组访问权限
     *
     * @param id 编号
     */
    void deleteModelGroupAccess(Long id);

    /**
     * 获得模型分组访问权限
     *
     * @param id 编号
     * @return 模型分组访问权限
     */
    ModelGroupAccessDO getModelGroupAccess(Long id);

    /**
     * 获得模型分组访问权限分页
     *
     * @param pageReqVO 分页查询
     * @return 模型分组访问权限分页
     */
    PageResult<ModelGroupAccessDO> getModelGroupAccessPage(ModelGroupAccessPageReqVO pageReqVO);

}