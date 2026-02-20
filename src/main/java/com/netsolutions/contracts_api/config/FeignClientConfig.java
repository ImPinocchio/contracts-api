package com.netsolutions.contracts_api.config;

import feign.auth.BasicAuthRequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignClientConfig {

    @Bean
    public BasicAuthRequestInterceptor basicAuthRequestInterceptor() {
        // Las credenciales para entrar al ms-clients
        return new BasicAuthRequestInterceptor("admin", "admin123");
    }
}