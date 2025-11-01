package com.esray.library_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI libraryOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("📚 Library API")
                        .description("Kütüphane Yönetim Sistemi - Spring Boot + MSSQL + Flyway + N-Tier yapı")
                        .version("v1.0.0"));
    }
}
