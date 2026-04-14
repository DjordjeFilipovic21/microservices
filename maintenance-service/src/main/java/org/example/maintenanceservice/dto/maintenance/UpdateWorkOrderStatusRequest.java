package org.example.maintenanceservice.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.example.maintenanceservice.entity.enums.WorkOrderStatus;

@Getter
@Setter
@Schema(description = "Zahtev za promenu statusa radnog naloga.")
public class UpdateWorkOrderStatusRequest {

    @NotNull
    @Schema(description = "Novi status radnog naloga.", example = "IN_PROGRESS")
    private WorkOrderStatus status;

    @Size(max = 255)
    @Schema(description = "Opis izvršene promene ili završetka.", example = "Tim je započeo radove.")
    private String note;
}
