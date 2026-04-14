package org.example.authservice.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.Instant;
import java.util.List;

@Builder
@Schema(description = "Javni prikaz korisnika bez API key vrednosti.")
public record UserResponse(
        @Schema(description = "Identifikator korisnika.", example = "1")
        Long id,

        @Schema(description = "Jedinstveno korisnicko ime.", example = "admin")
        String username,

        @Schema(description = "Ime korisnika.", example = "System")
        String firstName,

        @Schema(description = "Prezime korisnika.", example = "Admin")
        String lastName,

        @Schema(description = "Da li je korisnik aktivan.", example = "true")
        boolean active,

        @Schema(description = "Vreme kreiranja korisnika.", example = "2026-04-13T10:00:00Z")
        Instant createdAt,

        @Schema(description = "Uloge dodeljene korisniku.", example = "[\"ADMIN\"]")
        List<String> roles
) {
}
