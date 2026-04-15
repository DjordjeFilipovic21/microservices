package org.example.accommodationservice.integration;

import org.springframework.stereotype.Component;

@Component
public class BookingClientResultFactory {

    public <T> BookingClientResult<T> success(Long unitId, T payload) {
        return BookingClientResult.<T>builder()
                .status(IntegrationResultStatus.SUCCESS)
                .unitId(unitId)
                .payload(payload)
                .message("Booking service call completed successfully.")
                .build();
    }

    public <T> BookingClientResult<T> notFound(Long unitId) {
        return BookingClientResult.<T>builder()
                .status(IntegrationResultStatus.NOT_FOUND)
                .unitId(unitId)
                .message("Booking information for unit " + unitId + " was not found.")
                .build();
    }

    public <T> BookingClientResult<T> serviceUnavailable(Long unitId, Throwable throwable) {
        return BookingClientResult.<T>builder()
                .status(IntegrationResultStatus.SERVICE_UNAVAILABLE)
                .unitId(unitId)
                .message("Booking service is currently unavailable: " + throwable.getMessage())
                .build();
    }
}
