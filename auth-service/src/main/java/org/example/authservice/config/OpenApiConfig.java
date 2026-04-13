package org.example.authservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "Auth Service API",
                version = "v3-zadatak3",
                description = "Identitet korisnika i validacija X-API-KEY zaglavlja.",
                contact = @Contact(name = "Prog sistema team")
        ),
        servers = @Server(url = "http://localhost:8079", description = "Local environment")
)
public class OpenApiConfig {
}
