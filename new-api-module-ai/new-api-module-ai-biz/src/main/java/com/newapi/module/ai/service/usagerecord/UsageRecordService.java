package com.newapi.module.ai.service.usagerecord;

import com.newapi.framework.common.pojo.PageResult;
import com.newapi.module.ai.controller.admin.usagerecord.vo.UsageRecordPageReqVO;
import com.newapi.module.ai.controller.admin.usagerecord.vo.UsageRecordSaveReqVO;
import com.newapi.module.ai.dal.dataobject.usagerecord.UsageRecordDO;
import jakarta.validation.Valid;

/**
 * 使用日志 Service 接口
 *
 * @author 芋道源码
 */
public interface UsageRecordService {

    /**
     * 创建使用日志
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createUsageRecord(@Valid UsageRecordSaveReqVO createReqVO);

    /**
     * 更新使用日志
     *
     * @param updateReqVO 更新信息
     */
    void updateUsageRecord(@Valid UsageRecordSaveReqVO updateReqVO);

    /**
     * 删除使用日志
     *
     * @param id 编号
     */
    void deleteUsageRecord(Long id);

    /**
     * 获得使用日志
     *
     * @param id 编号
     * @return 使用日志
     */
    UsageRecordDO getUsageRecord(Long id);

    /**
     * 获得使用日志分页
     *
     * @param pageReqVO 分页查询
     * @return 使用日志分页
     */
    PageResult<UsageRecordDO> getUsageRecordPage(UsageRecordPageReqVO pageReqVO);

}