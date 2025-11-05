package com.newapi.module.ai.dal.dataobject.commonconfig.config;

import lombok.Data;

/**
 * 绘图设置配置类
 *
 * @author 芋道源码
 */
@Data
public class DrawConfig implements CommonConfigBase {
    /**
     * 是否启用
     */
    private Boolean enabled;

    /**
     * 是否允许调节
     */
    private Boolean allowAdjust;

    /**
     * 是否允许occount filter
     */
    private Boolean allowOccountFilter;

    /**
     * 是否清除用户提示词中的fast,relax,turbo参数
     */
    private Boolean clearPromptParams;

    /**
     * 是否上游地址替换为服务器地址
     */
    private Boolean replaceUpstreamUrl;

    /**
     * 是否检测必须成功才能进行放大等操作
     */
    private Boolean checkSuccessBeforeOperation;
}