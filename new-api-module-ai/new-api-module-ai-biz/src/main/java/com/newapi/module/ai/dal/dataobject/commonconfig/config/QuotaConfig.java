package com.newapi.module.ai.dal.dataobject.commonconfig.config;

import lombok.Data;

/**
 * 余额配置类
 *
 * @author 芋道源码
 */
@Data
public class QuotaConfig implements CommonConfigBase {
    /**
     * 新用户初始额度
     */
    private Integer initialQuota;

    /**
     * 请求预扣，请求结果后多退少补
     */
    private Integer requestDeduction;
}