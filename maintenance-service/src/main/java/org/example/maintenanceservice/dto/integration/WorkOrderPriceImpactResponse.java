package org.example.maintenanceservice.dto.integration;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;
import org.example.maintenanceservice.dto.maintenance.WorkOrderResponse;
import org.example.maintenanceservice.integration.IntegrationResultStatus;

@Value
@Builder
@Schema(description = "Prikaz radnog naloga uz daljinski price preview smeštajne jedinice.")
public class WorkOrderPriceImpactResponse {
    WorkOrderResponse workOrder;
    IntegrationResultStatus integrationStatus;
    String integrationMessage;
    RemoteUnitPricePreviewResponse unitPricePreview;
}
