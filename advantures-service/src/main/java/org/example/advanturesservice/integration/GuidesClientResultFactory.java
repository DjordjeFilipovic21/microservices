package org.example.advanturesservice.integration;

import org.springframework.stereotype.Component;

@Component
public class GuidesClientResultFactory {

    public <T> GuidesClientResult<T> success(T payload) {
        return GuidesClientResult.<T>builder()
                .status(IntegrationStatus.SUCCESS)
                .payload(payload)
                .message("OK")
                .build();
    }

    public <T> GuidesClientResult<T> fallback(T payload, String message) {
        return GuidesClientResult.<T>builder()
                .status(IntegrationStatus.FALLBACK)
                .payload(payload)
                .message(message)
                .build();
    }
}

