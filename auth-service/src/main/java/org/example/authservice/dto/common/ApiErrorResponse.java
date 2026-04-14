package org.example.authservice.dto.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.Instant;
import java.util.List;

@Builder
@Schema(description = "Uniforman format greske za Auth Service.")
public record ApiErrorResponse(
        @Schema(description = "Vreme nastanka greske.", example = "2026-04-13T10:00:00Z")
        Instant timestamp,

        @Schema(description = "HTTP status kod.", example = "401")
        int status,

        @Schema(description = "HTTP opis greske.", example = "Unauthorized")
        String error,

        @Schema(description = "Jasna poruka o gresci.", example = "Missing X-API-KEY header")
        String message,

        @Schema(description = "Putanja zahteva koji je izazvao gresku.", example = "/api/v1/auth/validate")
        String path,

        @Schema(description = "Lista validacionih gresaka, ako postoje.")
        List<String> validationErrors
) {
}
