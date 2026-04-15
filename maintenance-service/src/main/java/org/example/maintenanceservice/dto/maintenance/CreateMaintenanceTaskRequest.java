package org.example.maintenanceservice.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.example.maintenanceservice.entity.enums.WorkerSpecialty;

@Getter
@Setter
@Schema(description = "Zahtev za kreiranje zadatka održavanja.")
public class CreateMaintenanceTaskRequest {

    @NotBlank
    @Size(max = 120)
    @Schema(description = "Naziv zadatka.", example = "Generalno ciscenje")
    private String name;

    @NotBlank
    @Size(max = 255)
    @Schema(description = "Opis zadatka.", example = "Dubinsko ciscenje jedinice posle duzeg boravka.")
    private String description;

    @NotNull
    @Min(1)
    @Schema(description = "Procenjeno trajanje u minutima.", example = "180")
    private Integer estimatedDuration;

    @NotNull
    @Schema(description = "Specijalnost potrebna za izvršenje zadatka.", example = "CLEANER")
    private WorkerSpecialty requiredSpecialty;
}
