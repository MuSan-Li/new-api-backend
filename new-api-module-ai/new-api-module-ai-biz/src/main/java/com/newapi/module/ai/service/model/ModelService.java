package com.newapi.module.ai.service.model;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.module.ai.controller.admin.model.vo.ModelPageReqVO;
import com.newapi.module.ai.controller.admin.model.vo.ModelSaveReqVO;
import com.newapi.module.ai.dal.dataobject.model.ModelDO;
import jakarta.validation.Valid;

/**
 * 模型 Service 接口
 *
 * @author 芋道源码
 */
public interface ModelService {

    /**
     * 创建模型
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createModel(@Valid ModelSaveReqVO createReqVO);

    /**
     * 更新模型
     *
     * @param updateReqVO 更新信息
     */
    void updateModel(@Valid ModelSaveReqVO updateReqVO);

    /**
     * 删除模型
     *
     * @param id 编号
     */
    void deleteModel(Long id);

    /**
     * 获得模型
     *
     * @param id 编号
     * @return 模型
     */
    ModelDO getModel(Long id);

    /**
     * 获得模型分页
     *
     * @param pageReqVO 分页查询
     * @return 模型分页
     */
    PageResult<ModelDO> getModelPage(ModelPageReqVO pageReqVO);

}