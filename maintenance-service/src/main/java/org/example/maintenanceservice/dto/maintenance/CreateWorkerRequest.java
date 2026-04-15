package org.example.maintenanceservice.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.example.maintenanceservice.entity.enums.WorkerSpecialty;

@Getter
@Setter
@Schema(description = "Zahtev za kreiranje zaposlenog.")
public class CreateWorkerRequest {

    @NotBlank
    @Size(max = 80)
    @Schema(description = "Ime zaposlenog.", example = "Milan")
    private String firstName;

    @NotBlank
    @Size(max = 80)
    @Schema(description = "Prezime zaposlenog.", example = "Jovanovic")
    private String lastName;

    @NotBlank
    @Email
    @Size(max = 120)
    @Schema(description = "Email zaposlenog.", example = "milan.jovanovic@eco.rs")
    private String email;

    @NotNull
    @Schema(description = "Specijalnost zaposlenog.", example = "ELECTRICIAN")
    private WorkerSpecialty specialty;
}
