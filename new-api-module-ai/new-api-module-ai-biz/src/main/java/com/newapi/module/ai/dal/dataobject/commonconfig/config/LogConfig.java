package com.newapi.module.ai.dal.dataobject.commonconfig.config;

import lombok.Data;

/**
 * 日志设置配置类
 *
 * @author 芋道源码
 */
@Data
public class LogConfig implements CommonConfigBase {
    /**
     * 是否存储日志
     */
    private Boolean enabled;

    /**
     * 清理日志
     */
    private Boolean clearLog;
}