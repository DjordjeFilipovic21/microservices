package org.example.maintenanceservice.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

import java.time.Instant;

@Value
@Builder
@Schema(description = "Prikaz log zapisa održavanja.")
public class MaintenanceLogResponse {

    @Schema(description = "Identifikator log zapisa.", example = "1")
    Long id;

    @Schema(description = "Identifikator smeštajne jedinice.", example = "2")
    Long unitId;

    @Schema(description = "Identifikator radnog naloga.", example = "2")
    Long workOrderId;

    @Schema(description = "Opis izvršene intervencije.", example = "Zavrsena popravka rasvete i testirana instalacija.")
    String description;

    @Schema(description = "Vreme upisa loga.", example = "2026-06-15T14:30:00Z")
    Instant loggedAt;
}
