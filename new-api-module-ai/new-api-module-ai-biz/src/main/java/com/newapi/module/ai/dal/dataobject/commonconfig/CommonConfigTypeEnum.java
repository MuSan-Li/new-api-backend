package com.newapi.module.ai.dal.dataobject.commonconfig;

import com.newapi.module.ai.dal.dataobject.commonconfig.config.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 通用配置类型枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum CommonConfigTypeEnum {

    COMMON("common", "通用设置", CommonConfig.class),
    DRAW("draw", "绘图设置", DrawConfig.class),
    BLOCK_WORD("block_word", "屏蔽词设置", BlockWordConfig.class),
    LOG("log", "日志设置", LogConfig.class),
    MONITOR("monitor", "监控日志", MonitorConfig.class),
    QUOTA("quota", "额度设置", QuotaConfig.class),
    ;

    /**
     * 类型
     */
    private final String type;
    /**
     * 描述
     */
    private final String description;
    /**
     * 配置类
     */
    private final Class<? extends CommonConfigBase> configClass;

    /**
     * 获取配置类型对应的配置类
     *
     * @param type 配置类型
     * @return 配置类
     */
    public static Class<? extends CommonConfigBase> getConfigClass(String type) {
        for (CommonConfigTypeEnum value : values()) {
            if (value.getType().equals(type)) {
                return value.getConfigClass();
            }
        }
        throw new IllegalArgumentException(String.format("配置类型(%s) 不正确", type));
    }

}