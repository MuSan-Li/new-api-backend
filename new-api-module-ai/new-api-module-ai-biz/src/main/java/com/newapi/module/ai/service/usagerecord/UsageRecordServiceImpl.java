package com.newapi.module.ai.service.usagerecord;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.framework.common.util.object.BeanUtils;
import com.newapi.module.ai.controller.admin.usagerecord.vo.UsageRecordPageReqVO;
import com.newapi.module.ai.controller.admin.usagerecord.vo.UsageRecordSaveReqVO;
import com.newapi.module.ai.dal.dataobject.usagerecord.UsageRecordDO;
import com.newapi.module.ai.dal.mysql.usagerecord.UsageRecordMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.newapi.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.newapi.module.ai.enums.ErrorCodeConstants.*;

/**
 * 使用日志 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class UsageRecordServiceImpl implements UsageRecordService {

    @Resource
    private UsageRecordMapper usageRecordMapper;

    @Override
    public Long createUsageRecord(UsageRecordSaveReqVO createReqVO) {
        // 插入
        UsageRecordDO usageRecord = BeanUtils.toBean(createReqVO, UsageRecordDO.class);
        usageRecordMapper.insert(usageRecord);
        // 返回
        return usageRecord.getId();
    }

    @Override
    public void updateUsageRecord(UsageRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateUsageRecordExists(updateReqVO.getId());
        // 更新
        UsageRecordDO updateObj = BeanUtils.toBean(updateReqVO, UsageRecordDO.class);
        usageRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteUsageRecord(Long id) {
        // 校验存在
        validateUsageRecordExists(id);
        // 删除
        usageRecordMapper.deleteById(id);
    }

    private void validateUsageRecordExists(Long id) {
        if (usageRecordMapper.selectById(id) == null) {
            throw exception(USAGE_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public UsageRecordDO getUsageRecord(Long id) {
        return usageRecordMapper.selectById(id);
    }

    @Override
    public PageResult<UsageRecordDO> getUsageRecordPage(UsageRecordPageReqVO pageReqVO) {
        return usageRecordMapper.selectPage(pageReqVO);
    }

}