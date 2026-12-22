package com.shreyas.aegisops.config;

import com.shreyas.aegisops.interceptor.ApiMonitoringInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private ApiMonitoringInterceptor apiMonitoringInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(apiMonitoringInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/metrics/**");
    }
}