package com.newapi.module.ai.service.apitoken;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.module.ai.controller.admin.apitoken.vo.ApiTokenPageReqVO;
import com.newapi.module.ai.controller.admin.apitoken.vo.ApiTokenSaveReqVO;
import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import com.newapi.module.ai.dal.mysql.apitoken.ApiTokenMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.newapi.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.newapi.module.ai.enums.ErrorCodeConstants.*;

/**
 * API令牌 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ApiTokenServiceImpl implements ApiTokenService {

    @Resource
    private ApiTokenMapper apiTokenMapper;


    @Override
    public Long createApiToken(ApiTokenSaveReqVO createReqVO) {
        // 插入
        ApiTokenDO apiToken = BeanUtils.toBean(createReqVO, ApiTokenDO.class);
        apiTokenMapper.insert(apiToken);
        // 返回
        return apiToken.getId();
    }

    @Override
    public void updateApiToken(ApiTokenSaveReqVO updateReqVO) {
        // 校验存在
        validateApiTokenExists(updateReqVO.getId());
        // 更新
        ApiTokenDO updateObj = BeanUtils.toBean(updateReqVO, ApiTokenDO.class);
        apiTokenMapper.updateById(updateObj);
    }

    @Override
    public void deleteApiToken(Long id) {
        // 校验存在
        validateApiTokenExists(id);
        // 删除
        apiTokenMapper.deleteById(id);
    }

    private void validateApiTokenExists(Long id) {
        if (apiTokenMapper.selectById(id) == null) {
            throw exception(API_TOKEN_NOT_EXISTS);
        }
    }

    @Override
    public ApiTokenDO getApiToken(Long id) {
        return apiTokenMapper.selectById(id);
    }

    @Override
    public PageResult<ApiTokenDO> getApiTokenPage(ApiTokenPageReqVO pageReqVO) {
        return apiTokenMapper.selectPage(pageReqVO);
    }

    /**
     * 根据令牌值获取令牌信息
     *
     * @param token 令牌值
     * @return 令牌信息
     */
    @Override
    public ApiTokenDO getApiTokenByToken(String token) {
        return apiTokenMapper.selectOne(ApiTokenDO::getToken, token);
    }


}