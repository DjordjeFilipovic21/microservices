package org.example.maintenanceservice.integration;

import org.springframework.stereotype.Component;

@Component
public class AccommodationClientResultFactory {

    public <T> AccommodationClientResult<T> success(Long unitId, T payload) {
        return AccommodationClientResult.<T>builder()
                .status(IntegrationResultStatus.SUCCESS)
                .unitId(unitId)
                .payload(payload)
                .message("Accommodation service call completed successfully.")
                .build();
    }

    public <T> AccommodationClientResult<T> notFound(Long unitId) {
        return AccommodationClientResult.<T>builder()
                .status(IntegrationResultStatus.NOT_FOUND)
                .unitId(unitId)
                .message("Unit with id " + unitId + " was not found in accommodation-service.")
                .build();
    }

    public <T> AccommodationClientResult<T> serviceUnavailable(Long unitId, Throwable throwable) {
        return AccommodationClientResult.<T>builder()
                .status(IntegrationResultStatus.SERVICE_UNAVAILABLE)
                .unitId(unitId)
                .message("Accommodation service is currently unavailable: " + throwable.getMessage())
                .build();
    }

    public <T> AccommodationClientResult<T> invalid(Long unitId, String message) {
        return AccommodationClientResult.<T>builder()
                .status(IntegrationResultStatus.INVALID_RESPONSE)
                .unitId(unitId)
                .message(message)
                .build();
    }
}
