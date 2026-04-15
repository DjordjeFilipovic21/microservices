package org.example.maintenanceservice.integration;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class AccommodationClientResult<T> {
    IntegrationResultStatus status;
    Long unitId;
    T payload;
    String message;

    public boolean isSuccess() {
        return status == IntegrationResultStatus.SUCCESS;
    }
}
