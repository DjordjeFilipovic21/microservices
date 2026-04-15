package org.example.gatewayservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "Gateway Service API",
                version = "v3-zadatak3",
                description = "Centralni ulaz u sistem i rutiranje ka internim mikroservisima.",
                contact = @Contact(name = "Prog sistema team")
        ),
        servers = @Server(url = "http://localhost:8080", description = "Local environment")
)
public class OpenApiConfig {
}
