package com.newapi.module.ai.config;

import com.newapi.framework.common.exception.util.ServiceExceptionUtil;
import com.newapi.module.ai.dal.dataobject.apitoken.ApiTokenDO;
import com.newapi.module.ai.service.apitoken.ApiTokenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import static com.newapi.module.ai.enums.ErrorCodeConstants.API_TOKEN_INVALID;
import static com.newapi.module.ai.enums.ErrorCodeConstants.API_TOKEN_NOT_EXISTS;

@Component
@RequiredArgsConstructor
public class ApiTokenInterceptor implements HandlerInterceptor {

    private final ApiTokenService apiTokenService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 获取Authorization头
        String authorization = request.getHeader("Authorization");
        if (!StringUtils.hasText(authorization) || !authorization.startsWith("Bearer ")) {
            throw ServiceExceptionUtil.exception(API_TOKEN_INVALID);
        }

        // 提取token
        String token = authorization.substring(7);
        if (!StringUtils.hasText(token)) {
            throw ServiceExceptionUtil.exception(API_TOKEN_INVALID);
        }


        // 验证token
        ApiTokenDO apiToken = apiTokenService.getApiTokenByToken(token);
        if (apiToken == null) {
            throw ServiceExceptionUtil.exception(API_TOKEN_NOT_EXISTS);
        }

        return true;
    }
} 