package org.example.accommodationservice.integration;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class BookingClientResult<T> {
    IntegrationResultStatus status;
    Long unitId;
    T payload;
    String message;

    public boolean isSuccess() {
        return status == IntegrationResultStatus.SUCCESS;
    }
}
