package org.example.maintenanceservice.dto.integration;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.util.List;

@Value
@Builder
public class RemoteUnitResponse {
    Long id;
    String name;
    String type;
    BigDecimal basePricePerNight;
    RemoteAddressResponse address;
    List<RemoteFacilityResponse> facilities;
}
