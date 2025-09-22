package com.yeppplus.example.common.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class FaviconFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String path = httpRequest.getRequestURI();
        
        if (path.endsWith("/favicon.ico") || 
            path.endsWith("/apple-touch-icon.png") || 
            path.endsWith("/apple-touch-icon-precomposed.png")) {
            HttpServletResponse httpResponse = (HttpServletResponse) response;
            httpResponse.setStatus(HttpServletResponse.SC_NO_CONTENT); // 204 No Content 반환
            return; // 요청 종료, 추가 처리 없음
        }
        
        chain.doFilter(request, response); // 다른 요청은 정상 처리
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // 초기화 로직 (필요 시 추가)
    }

    @Override
    public void destroy() {
        // 종료 로직 (필요 시 추가)
    }
}