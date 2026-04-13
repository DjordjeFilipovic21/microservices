package org.example.authservice.dto.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.Instant;

@Builder
@Schema(description = "Osnovni status Auth Service mikroservisa.")
public record SystemStatusResponse(
        @Schema(description = "Naziv mikroservisa.", example = "auth-service")
        String serviceName,

        @Schema(description = "Verzija implementacije.", example = "v3-zadatak3")
        String version,

        @Schema(description = "Vreme generisanja odgovora.", example = "2026-04-13T10:00:00Z")
        Instant timestamp,

        @Schema(description = "Status servisa.", example = "UP")
        String status
) {
}
