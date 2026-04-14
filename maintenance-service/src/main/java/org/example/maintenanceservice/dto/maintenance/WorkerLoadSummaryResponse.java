package org.example.maintenanceservice.dto.maintenance;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "Agregirani prikaz opterećenja radnika kroz aktivne naloge.")
public class WorkerLoadSummaryResponse {
    @Schema(description = "Identifikator radnika.", example = "1")
    private Long workerId;

    @Schema(description = "Puno ime radnika.", example = "Milan Jovanovic")
    private String workerName;

    @Schema(description = "Broj aktivnih naloga.", example = "2")
    private long activeOrders;

    @Schema(description = "Ukupno procenjeno vreme aktivnih naloga u minutima.", example = "240")
    private long totalEstimatedMinutes;
}
