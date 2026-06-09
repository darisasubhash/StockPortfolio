package com.project.stockportfolio.config;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI().info(new Info()
                        .title("Stock Portfolio Management API")
                        .version("1.0")
                        .description("tock Portfolio Management System with JWT Authentication, " +
                                "Kafka, RabbitMQ, Email Notifications and Real-Time Stock Price Updates"))
                .components(new Components().addSecuritySchemes("bearerAuth",
                                        new SecurityScheme()
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")))
                .addSecurityItem(new SecurityRequirement()
                                .addList("bearerAuth"));
    }
}