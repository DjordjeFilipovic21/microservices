package org.example.maintenanceservice.dto.integration;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;
import org.example.maintenanceservice.dto.maintenance.WorkOrderResponse;
import org.example.maintenanceservice.integration.IntegrationResultStatus;

@Value
@Builder
@Schema(description = "Kombinovani prikaz lokalnog naloga i rezultata poziva ka accommodation servisu.")
public class WorkOrderIntegrationContextResponse {
    WorkOrderResponse workOrder;
    IntegrationResultStatus integrationStatus;
    String integrationMessage;
    RemoteUnitResponse remoteUnit;
}
