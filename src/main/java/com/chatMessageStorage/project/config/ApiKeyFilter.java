package com.chatMessageStorage.project.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class ApiKeyFilter implements Filter {
    @Value("${security.api-key:}")
    private String apiKey;

    private static final String HEADER = "X-API-KEY";

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        String key = request.getHeader(HEADER);
        if (apiKey == null || apiKey.isEmpty()) {
            chain.doFilter(req, res);
            return;
        }
        if (key == null || !apiKey.equals(key)) {
            HttpServletResponse response = (HttpServletResponse) res;
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("error:Unauthorized");
            return;
        }
        chain.doFilter(req, res);
    }
}
