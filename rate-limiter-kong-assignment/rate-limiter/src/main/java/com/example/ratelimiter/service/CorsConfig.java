package com.example.ratelimiter.service;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/proxy/**")
                .allowedOrigins("*")              // allow all origins
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // include OPTIONS
                .allowedHeaders("*");
    }
}