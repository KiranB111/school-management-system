package com.example.school_management_system.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;

import org.springframework.context.annotation.*;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI(){

        return new OpenAPI()

                .info(new Info()

                        .title("School Management System API")

                        .version("1.0")

                        .description("Production Ready Backend")

                );

    }

}
