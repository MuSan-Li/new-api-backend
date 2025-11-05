package com.newapi.module.ai.service.modelgroupaccess;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.module.ai.controller.admin.modelgroupaccess.vo.ModelGroupAccessPageReqVO;
import com.newapi.module.ai.controller.admin.modelgroupaccess.vo.ModelGroupAccessSaveReqVO;
import com.newapi.module.ai.dal.dataobject.modelgroupaccess.ModelGroupAccessDO;
import com.newapi.module.ai.dal.mysql.modelgroupaccess.ModelGroupAccessMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.newapi.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.newapi.module.ai.enums.ErrorCodeConstants.*;

/**
 * 模型分组访问权限 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ModelGroupAccessServiceImpl implements ModelGroupAccessService {

    @Resource
    private ModelGroupAccessMapper modelGroupAccessMapper;

    @Override
    public Long createModelGroupAccess(ModelGroupAccessSaveReqVO createReqVO) {
        // 插入
        ModelGroupAccessDO modelGroupAccess = BeanUtils.toBean(createReqVO, ModelGroupAccessDO.class);
        modelGroupAccessMapper.insert(modelGroupAccess);
        // 返回
        return modelGroupAccess.getId();
    }

    @Override
    public void updateModelGroupAccess(ModelGroupAccessSaveReqVO updateReqVO) {
        // 校验存在
        validateModelGroupAccessExists(updateReqVO.getId());
        // 更新
        ModelGroupAccessDO updateObj = BeanUtils.toBean(updateReqVO, ModelGroupAccessDO.class);
        modelGroupAccessMapper.updateById(updateObj);
    }

    @Override
    public void deleteModelGroupAccess(Long id) {
        // 校验存在
        validateModelGroupAccessExists(id);
        // 删除
        modelGroupAccessMapper.deleteById(id);
    }

    private void validateModelGroupAccessExists(Long id) {
        if (modelGroupAccessMapper.selectById(id) == null) {
            throw exception(MODEL_GROUP_ACCESS_NOT_EXISTS);
        }
    }

    @Override
    public ModelGroupAccessDO getModelGroupAccess(Long id) {
        return modelGroupAccessMapper.selectById(id);
    }

    @Override
    public PageResult<ModelGroupAccessDO> getModelGroupAccessPage(ModelGroupAccessPageReqVO pageReqVO) {
        return modelGroupAccessMapper.selectPage(pageReqVO);
    }

}