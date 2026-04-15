package org.example.gatewayservice.dto.system;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "Osnovni status Gateway Service mikroservisa.")
public record SystemStatusResponse(
        @Schema(description = "Naziv mikroservisa.", example = "gateway-service")
        String serviceName,

        @Schema(description = "Verzija implementacije.", example = "v3-zadatak3")
        String version,

        @Schema(description = "Vreme generisanja odgovora.", example = "2026-04-14T10:00:00Z")
        Instant timestamp,

        @Schema(description = "Status servisa.", example = "UP")
        String status
) {
}
