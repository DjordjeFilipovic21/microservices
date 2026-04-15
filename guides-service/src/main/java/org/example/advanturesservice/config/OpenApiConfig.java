package org.example.advanturesservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "Guides Service API",
                version = "v1",
                description = "Servis za upravljanje vodicima i sertifikatima",
                contact = @Contact(name = "PS project team")
        ),
        servers = @Server(url = "http://localhost:8086", description = "Local environment")
)
public class OpenApiConfig {
}

