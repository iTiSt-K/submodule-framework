package com.yeppplus.example.common.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
    info = @Info(
        title = "API Documentation",
        description = "API documentation with error code list available at /api/docs/error-codes",
        version = "1.0.0"
    )
)
public class OpenApiConfig {
}