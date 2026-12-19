package com.sprinsec.pulse_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
    @Bean
      OpenAPI pulseOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Pulse API")
                .version("1.0")
                .description("Dead man's switch monitoring for background jobs"));
    }
}
