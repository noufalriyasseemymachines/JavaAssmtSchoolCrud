package com.example.StudentCrudWithDb.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.info.Info;
@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("CRUD API with MongoDB")
                        .version("1.0")
                        .description("API documentation for CRUD application using MongoDB and Spring Boot 3"));
    }
}
