package org.example.authservice.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.util.List;

@Builder
@Schema(description = "Rezultat validacije X-API-KEY zaglavlja za Gateway filter.")
public record AuthValidationResponse(
        @Schema(description = "Da li je prosledjeni API key validan.", example = "true")
        boolean valid,

        @Schema(description = "Identifikator autentifikovanog korisnika.", example = "1")
        Long userId,

        @Schema(description = "Korisnicko ime autentifikovanog korisnika.", example = "admin")
        String username,

        @Schema(description = "Uloge korisnika koje Gateway koristi za odluku o pristupu ruti.", example = "[\"ADMIN\"]")
        List<String> roles
) {
}
