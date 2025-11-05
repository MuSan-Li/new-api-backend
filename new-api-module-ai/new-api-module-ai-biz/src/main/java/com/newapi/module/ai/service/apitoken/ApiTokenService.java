package com.newapi.module.ai.service.apitoken;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.module.ai.controller.admin.apitoken.vo.ApiTokenPageReqVO;
import com.newapi.module.ai.controller.admin.apitoken.vo.ApiTokenSaveReqVO;
import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import jakarta.validation.Valid;

/**
 * API令牌 Service 接口
 *
 * @author 芋道源码
 */
public interface ApiTokenService {

    /**
     * 创建API令牌
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createApiToken(@Valid ApiTokenSaveReqVO createReqVO);

    /**
     * 更新API令牌
     *
     * @param updateReqVO 更新信息
     */
    void updateApiToken(@Valid ApiTokenSaveReqVO updateReqVO);

    /**
     * 删除API令牌
     *
     * @param id 编号
     */
    void deleteApiToken(Long id);

    /**
     * 获得API令牌
     *
     * @param id 编号
     * @return API令牌
     */
    ApiTokenDO getApiToken(Long id);

    /**
     * 获得API令牌分页
     *
     * @param pageReqVO 分页查询
     * @return API令牌分页
     */
    PageResult<ApiTokenDO> getApiTokenPage(ApiTokenPageReqVO pageReqVO);

    ApiTokenDO getApiTokenByToken(String token);


}