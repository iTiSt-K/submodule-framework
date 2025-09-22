package com.yeppplus.example.common.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

// @Configuration
public class MessageSourceConfig {

    // 이 클래스는 메시지 소스 설정을 위한 빈을 정의할 수 있습니다.
    // 예를 들어, 국제화(i18n)를 위한 메시지 프로퍼티 파일을 로드하는 설정 등을 포함할 수 있습니다.

    // @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasename("classpath:messages/messages");
        messageSource.setDefaultEncoding("UTF-8");
        return messageSource;
    }
}