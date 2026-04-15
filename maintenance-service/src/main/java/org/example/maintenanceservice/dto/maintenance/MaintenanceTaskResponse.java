package org.example.maintenanceservice.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;
import org.example.maintenanceservice.entity.enums.WorkerSpecialty;

@Value
@Builder
@Schema(description = "Prikaz zadatka održavanja.")
public class MaintenanceTaskResponse {

    @Schema(description = "Identifikator zadatka.", example = "1")
    Long id;

    @Schema(description = "Naziv zadatka.", example = "Generalno ciscenje")
    String name;

    @Schema(description = "Opis zadatka.", example = "Dubinsko ciscenje jedinice posle duzeg boravka.")
    String description;

    @Schema(description = "Procenjeno trajanje u minutima.", example = "180")
    Integer estimatedDuration;

    @Schema(description = "Potrebna specijalnost za zadatak.", example = "CLEANER")
    WorkerSpecialty requiredSpecialty;
}
