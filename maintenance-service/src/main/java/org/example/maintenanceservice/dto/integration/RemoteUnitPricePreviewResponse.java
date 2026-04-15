package org.example.maintenanceservice.dto.integration;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class RemoteUnitPricePreviewResponse {
    Long unitId;
    long nights;
    BigDecimal baseAmount;
    BigDecimal facilitySurcharge;
    BigDecimal totalAmount;
}
