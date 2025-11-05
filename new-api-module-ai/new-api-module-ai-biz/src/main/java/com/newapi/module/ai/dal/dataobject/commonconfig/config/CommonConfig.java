package com.newapi.module.ai.dal.dataobject.commonconfig.config;

import lombok.Data;

/**
 * 通用设置配置类
 *
 * @author 芋道源码
 */
@Data
public class CommonConfig implements CommonConfigBase {
    /**
     * 设置失败重试次数
     */
    private Integer retryCount;

    /**
     * 文档地址设置
     */
    private String docUrl;

    /**
     * 货币显示设置
     */
    private String currency;

    /**
     * 显示和用户设置
     */
    private String displayConfig;
}