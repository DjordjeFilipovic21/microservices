package org.example.maintenanceservice.dto.integration;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class RemoteFacilityResponse {
    Long id;
    String name;
    BigDecimal fixedPriceIncrement;
}
