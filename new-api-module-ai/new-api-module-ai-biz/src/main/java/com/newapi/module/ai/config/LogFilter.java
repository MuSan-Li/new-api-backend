package com.newapi.module.ai.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpRequestDecorator;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import reactor.core.publisher.Flux;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.charset.StandardCharsets;

/**
 * 日志过滤器，用于记录请求和响应
 */
@Slf4j
@Configuration
public class LogFilter {

    @Bean
    @Order(-1)
    public WebFilter loggingFilter() {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();
            String path = request.getURI().getPath();

            // 跳过静态资源请求的日志记录
            if (path.startsWith("/static/") || path.startsWith("/favicon.ico")) {
                return chain.filter(exchange);
            }

            long startTime = System.currentTimeMillis();
            log.debug("请求开始 - 路径: {}, 方法: {}", path, request.getMethod());

            // 装饰请求和响应以记录请求体和响应体
            ServerWebExchange loggingExchange = decorateExchange(exchange, startTime);

            return chain.filter(loggingExchange)
                    .doOnSuccess(v ->
                            log.debug("请求结束 - 路径: {}, 耗时: {}ms",
                                    path, System.currentTimeMillis() - startTime))
                    .doOnError(e ->
                            log.error("请求异常 - 路径: {}, 错误: {}, 耗时: {}ms",
                                    path, e.getMessage(), System.currentTimeMillis() - startTime));
        };
    }

    private ServerWebExchange decorateExchange(ServerWebExchange exchange, long startTime) {
        // 装饰请求
        ServerHttpRequest decoratedRequest = new ServerHttpRequestDecorator(exchange.getRequest()) {
            @Override
            public Flux<DataBuffer> getBody() {
                return super.getBody().doOnNext(buffer -> {
                    try {
                        // 创建一个副本而不消费原始数据
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        Channels.newChannel(baos).write(buffer.asByteBuffer().asReadOnlyBuffer());
                        String body = baos.toString(StandardCharsets.UTF_8);

                        // 仅在非二进制内容时记录请求体
                        if (body.length() < 1024 && body.matches("\\A\\p{ASCII}*\\z")) {
                            log.debug("请求体: {}", body);
                        } else {
                            log.debug("请求体: [二进制数据或过大，已忽略日志记录]");
                        }
                    } catch (IOException e) {
                        log.warn("记录请求体时发生错误: {}", e.getMessage());
                    }
                });
            }
        };


        return exchange.mutate()
                .request(decoratedRequest)
                .response(exchange.getResponse())
                .build();
    }
} 