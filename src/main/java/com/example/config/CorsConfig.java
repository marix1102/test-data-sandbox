package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // 允許專案內所有的 API 路徑 (例如 /api/products)
                        .allowedOrigins("http://localhost:8080") // 精準允許您的 Vue 前端來源網址
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 允許的 HTTP 方法
                        .allowedHeaders("*") // 允許的請求標頭 (Header)
                        .allowCredentials(true) // 允許前端請求攜帶 Cookie 或認證資訊
                        .maxAge(3600); // 預檢請求 (Preflight) 的快取時間，單位為秒
            }
        };
    }
}
