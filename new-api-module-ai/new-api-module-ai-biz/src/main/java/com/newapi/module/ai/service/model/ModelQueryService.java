package com.newapi.module.ai.service.model;

import com.newapi.framework.common.exception.util.ServiceExceptionUtil;
import com.newapi.module.ai.dal.dataobject.model.ModelDO;
import com.newapi.module.ai.dal.mysql.model.ModelMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import static com.newapi.module.ai.enums.ErrorCodeConstants.MODEL_NOT_EXISTS;

/**
 * 模型查询服务
 * 用于根据模型名称查询模型信息
 */
@Service
@Slf4j
public class ModelQueryService {

    @Resource
    private ModelMapper modelMapper;


    /**
     * 根据模型名称获取模型信息
     *
     * @param modelName 模型名称
     * @return 模型信息
     */
    public ModelDO getModelByName(String modelName) {
        ModelDO model = modelMapper.selectOne(ModelDO::getModelKey, modelName);
        if (model == null) {
            log.warn("模型不存在: {}", modelName);
            throw ServiceExceptionUtil.exception(MODEL_NOT_EXISTS);
        }
        return model;
    }
}