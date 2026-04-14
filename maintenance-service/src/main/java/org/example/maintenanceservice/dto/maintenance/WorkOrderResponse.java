package org.example.maintenanceservice.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;
import org.example.maintenanceservice.entity.enums.WorkOrderStatus;

import java.time.LocalDate;

@Value
@Builder
@Schema(description = "Prikaz radnog naloga.")
public class WorkOrderResponse {

    @Schema(description = "Identifikator radnog naloga.", example = "1")
    Long id;

    @Schema(description = "Identifikator smeštajne jedinice.", example = "1")
    Long unitId;

    @Schema(description = "Zaduženi radnik.")
    WorkerResponse worker;

    @Schema(description = "Tip maintenance task-a.")
    MaintenanceTaskResponse task;

    @Schema(description = "Status naloga.", example = "PENDING")
    WorkOrderStatus status;

    @Schema(description = "Planirani datum izvršenja.", example = "2026-07-09")
    LocalDate scheduledDate;

    @Schema(description = "Datum završetka, ako postoji.", example = "2026-07-09")
    LocalDate completionDate;

    @Schema(description = "Napomena.", example = "Priprema za novu sezonu")
    String note;
}
