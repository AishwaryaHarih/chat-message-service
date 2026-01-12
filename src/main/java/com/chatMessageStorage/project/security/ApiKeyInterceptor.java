package com.chatMessageStorage.project.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ApiKeyInterceptor implements HandlerInterceptor {
	
	@Value("${security.api-key}")
    private String apiKey;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
    	String uri = request.getRequestURI();
    	if (uri.startsWith("/swagger-ui") || uri.startsWith("/v3/api-docs") || uri.equals("/swagger-ui.html")) {
            return true;
        }

        String requestKey = request.getHeader("X-API-KEY");

        if (requestKey == null || !requestKey.equals(apiKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid API Key");
            return false;
        }
        return true;
    }

}
