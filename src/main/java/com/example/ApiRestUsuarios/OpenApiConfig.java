package com.example.ApiRestUsuarios;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API Usuarios",
                version = "1.0",
                description = "API REST de ejemplo para gestionar usuarios",
                contact = @Contact(name = "Equipo", email = "dev@example.com"),
                license = @License(name = "MIT")
        )
)
public class OpenApiConfig {

}
