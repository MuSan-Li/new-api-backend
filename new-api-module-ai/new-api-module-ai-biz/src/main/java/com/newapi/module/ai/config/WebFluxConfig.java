//package com.newapi.module.ai.controller.config;
//
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.codec.ServerCodecConfigurer;
//import org.springframework.web.reactive.config.EnableWebFlux;
//import org.springframework.web.reactive.config.WebFluxConfigurer;
//
//@Configuration
//@EnableWebFlux
//public class WebFluxConfig implements WebFluxConfigurer {
//
//    @Override
//    public void configureHttpMessageCodecs(ServerCodecConfigurer configurer) {
//        // 确保SSE编码器被正确配置
//        configurer.defaultCodecs().enableLoggingRequestDetails(true);
//    }
//}