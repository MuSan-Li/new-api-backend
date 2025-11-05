package com.newapi.module.ai.dal.dataobject.commonconfig.config;

import lombok.Data;

/**
 * 监控日志配置类
 *
 * @author 芋道源码
 */
@Data
public class MonitorConfig implements CommonConfigBase {
    /**
     * 设置渠道最长响应时间，失败后可自动禁用，通过启可自动启用
     */
    private Integer maxResponseTime;

    /**
     * 可设置是否失败禁用，通过启用
     */
    private Boolean autoDisableOnFailure;

    /**
     * 设置频度探测阈值
     */
    private Integer frequencyThreshold;

    /**
     * 设置自动禁用的关键词
     */
    private String disableKeywords;
}