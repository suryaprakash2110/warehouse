//// src/main/java/com/example/warehouse/config/WebConfig.java
//package com.example.warehouse.config;
//
//import com.example.warehouse.interceptor.LoggingInterceptor;
//import com.example.warehouse.interceptor.PerformanceInterceptor;
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//@Configuration
//@RequiredArgsConstructor
//public class WebConfig implements WebMvcConfigurer {
//    
//    private final LoggingInterceptor loggingInterceptor;
//    private final PerformanceInterceptor performanceInterceptor;
//    
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(loggingInterceptor).addPathPatterns("/**");
//        registry.addInterceptor(performanceInterceptor).addPathPatterns("/**");
//    }
//}