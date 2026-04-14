package org.example.maintenanceservice.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;
import org.example.maintenanceservice.entity.enums.WorkerSpecialty;

@Value
@Builder
@Schema(description = "Prikaz zaposlenog.")
public class WorkerResponse {

    @Schema(description = "Identifikator zaposlenog.", example = "1")
    Long id;

    @Schema(description = "Ime zaposlenog.", example = "Milan")
    String firstName;

    @Schema(description = "Prezime zaposlenog.", example = "Jovanovic")
    String lastName;

    @Schema(description = "Email zaposlenog.", example = "milan.jovanovic@eco.rs")
    String email;

    @Schema(description = "Specijalnost zaposlenog.", example = "ELECTRICIAN")
    WorkerSpecialty specialty;
}
