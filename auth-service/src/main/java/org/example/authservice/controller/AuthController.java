package org.example.authservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.authservice.dto.auth.AuthValidationResponse;
import org.example.authservice.service.AuthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Auth", description = "Validacija identiteta preko X-API-KEY zaglavlja.")
public class AuthController {

    public static final String API_KEY_HEADER = "X-API-KEY";

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/validate")
    @Operation(
            summary = "Validira API key",
            description = "Gateway poziva ovaj endpoint sa X-API-KEY zaglavljem i dobija identitet korisnika i uloge."
    )
    public AuthValidationResponse validate(
            @Parameter(description = "Jedinstveni API key korisnika.", required = true, example = "admin-api-key")
            @RequestHeader(value = API_KEY_HEADER, required = false) String apiKey) {
        return authService.validateApiKey(apiKey);
    }
}
