package com.newapi.module.ai.service.commonconfig;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.module.ai.controller.admin.commonconfig.vo.CommonConfigPageReqVO;
import com.newapi.module.ai.controller.admin.commonconfig.vo.CommonConfigSaveReqVO;
import com.newapi.module.ai.dal.dataobject.commonconfig.CommonConfigDO;
import jakarta.validation.Valid;

/**
 * 参数配置 Service 接口
 *
 * @author 芋道源码
 */
public interface CommonConfigService {

    /**
     * 创建参数配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createCommonConfig(@Valid CommonConfigSaveReqVO createReqVO);

    /**
     * 更新参数配置
     *
     * @param updateReqVO 更新信息
     */
    void updateCommonConfig(@Valid CommonConfigSaveReqVO updateReqVO);

    /**
     * 删除参数配置
     *
     * @param id 编号
     */
    void deleteCommonConfig(Integer id);

    /**
     * 获得参数配置
     *
     * @param id 编号
     * @return 参数配置
     */
    CommonConfigDO getCommonConfig(Integer id);

    /**
     * 获得参数配置分页
     *
     * @param pageReqVO 分页查询
     * @return 参数配置分页
     */
    PageResult<CommonConfigDO> getCommonConfigPage(CommonConfigPageReqVO pageReqVO);

}