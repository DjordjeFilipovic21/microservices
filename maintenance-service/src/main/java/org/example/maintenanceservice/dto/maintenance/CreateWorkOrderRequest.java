package org.example.maintenanceservice.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Schema(description = "Zahtev za kreiranje radnog naloga.")
public class CreateWorkOrderRequest {

    @NotNull
    @Positive
    @Schema(description = "Identifikator smeštajne jedinice iz drugog servisa.", example = "1")
    private Long unitId;

    @NotNull
    @Schema(description = "Identifikator radnika.", example = "2")
    private Long workerId;

    @NotNull
    @Schema(description = "Identifikator maintenance task zapisa.", example = "1")
    private Long taskId;

    @NotNull
    @FutureOrPresent
    @Schema(description = "Planirani datum izvršenja.", example = "2026-07-09")
    private LocalDate scheduledDate;

    @Size(max = 255)
    @Schema(description = "Napomena uz radni nalog.", example = "Priprema za novu sezonu")
    private String note;
}
