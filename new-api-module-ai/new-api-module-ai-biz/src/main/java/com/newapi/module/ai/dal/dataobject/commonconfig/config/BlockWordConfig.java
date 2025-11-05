package com.newapi.module.ai.dal.dataobject.commonconfig.config;

import lombok.Data;

/**
 * 屏蔽词设置配置类
 *
 * @author 芋道源码
 */
@Data
public class BlockWordConfig implements CommonConfigBase {
    /**
     * 设置屏蔽词
     */
    private String blockWords;

    /**
     * 是否开启屏蔽词
     */
    private Boolean enabled;
}