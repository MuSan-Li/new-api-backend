package com.newapi.module.ai.service.commonconfig;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.module.ai.controller.admin.commonconfig.vo.CommonConfigPageReqVO;
import com.newapi.module.ai.controller.admin.commonconfig.vo.CommonConfigSaveReqVO;
import com.newapi.module.ai.dal.dataobject.commonconfig.CommonConfigDO;
import com.newapi.module.ai.dal.mysql.commonconfig.CommonConfigMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.newapi.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.newapi.module.ai.enums.ErrorCodeConstants.*;

/**
 * 参数配置 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class CommonConfigServiceImpl implements CommonConfigService {

    @Resource
    private CommonConfigMapper commonConfigMapper;

    @Override
    public Integer createCommonConfig(CommonConfigSaveReqVO createReqVO) {
        // 插入
        CommonConfigDO commonConfig = BeanUtils.toBean(createReqVO, CommonConfigDO.class);
        commonConfigMapper.insert(commonConfig);
        // 返回
        return commonConfig.getId();
    }

    @Override
    public void updateCommonConfig(CommonConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateCommonConfigExists(updateReqVO.getId());
        // 更新
        CommonConfigDO updateObj = BeanUtils.toBean(updateReqVO, CommonConfigDO.class);
        commonConfigMapper.updateById(updateObj);
    }

    @Override
    public void deleteCommonConfig(Integer id) {
        // 校验存在
        validateCommonConfigExists(id);
        // 删除
        commonConfigMapper.deleteById(id);
    }

    private void validateCommonConfigExists(Integer id) {
        if (commonConfigMapper.selectById(id) == null) {
            throw exception(COMMON_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public CommonConfigDO getCommonConfig(Integer id) {
        return commonConfigMapper.selectById(id);
    }

    @Override
    public PageResult<CommonConfigDO> getCommonConfigPage(CommonConfigPageReqVO pageReqVO) {
        return commonConfigMapper.selectPage(pageReqVO);
    }

}