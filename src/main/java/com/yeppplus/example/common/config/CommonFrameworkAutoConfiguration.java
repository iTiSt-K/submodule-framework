package com.yeppplus.example.common.config;

import com.yeppplus.example.common.filter.FaviconFilter;
import com.yeppplus.example.common.util.MessageUtil;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

@Configuration
@ComponentScan(basePackages = "com.yeppplus.example")

@ComponentScan(basePackages = {
    "com.yeppplus.example.common",     // 공통 프레임워크 패키지
	"com.yeppplus.example.common_framework"     // 공통 프레임워크 EP 서비스 패키지
})
public class CommonFrameworkAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasename("classpath:messages/messages");
        messageSource.setDefaultEncoding("UTF-8");
        return messageSource;
    }

    @Bean
    @ConditionalOnMissingBean
    public MessageUtil messageUtil(MessageSource messageSource) {
        return new MessageUtil(messageSource);
    }

    @Bean
    public FilterRegistrationBean<FaviconFilter> faviconFilter() {
        FilterRegistrationBean<FaviconFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new FaviconFilter());
        registrationBean.addUrlPatterns(
            "/favicon.ico",
            "/apple-touch-icon.png",
            "/apple-touch-icon-precomposed.png"
        ); // 처리할 URL 패턴
        registrationBean.setOrder(1); // 필터 우선순위 (낮을수록 먼저 실행)
        return registrationBean;
    }
}