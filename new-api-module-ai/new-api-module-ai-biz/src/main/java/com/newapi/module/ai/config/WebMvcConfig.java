package com.newapi.module.ai.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

    private final ApiTokenInterceptor apiTokenInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(apiTokenInterceptor)
                .addPathPatterns("/**/v1/chat/completions")  // 使用通配符匹配任意前缀的聊天完成API
                .addPathPatterns("/**/v1/models")           // 使用通配符匹配任意前缀的模型列表API
                .order(1);  // 设置拦截器优先级
    }
} 