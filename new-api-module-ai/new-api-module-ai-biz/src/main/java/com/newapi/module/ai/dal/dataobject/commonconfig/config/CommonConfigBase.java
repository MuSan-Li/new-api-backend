package com.newapi.module.ai.dal.dataobject.commonconfig.config;

import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * 通用配置的基础接口
 * 不同类型的配置通过子类实现该接口来定义各自的配置结构
 *
 * @author 芋道源码
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS)
// @JsonTypeInfo 注解的作用，Jackson 多态
// 1. 序列化到数据库时，增加 @class 属性
// 2. 反序列化到内存对象时，通过 @class 属性，可以创建出正确的类型
public interface CommonConfigBase {
}