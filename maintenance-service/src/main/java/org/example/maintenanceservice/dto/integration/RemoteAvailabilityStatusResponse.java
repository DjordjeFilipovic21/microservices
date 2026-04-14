package org.example.maintenanceservice.dto.integration;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class RemoteAvailabilityStatusResponse {
    Long unitId;
    String unitName;
    LocalDate checkedDate;
    boolean available;
    String blockingReason;
}
