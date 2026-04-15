package org.example.advanturesservice.integration;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class GuidesClientResult<T> {
    IntegrationStatus status;
    T payload;
    String message;

    public boolean isSuccess() {
        return status == IntegrationStatus.SUCCESS;
    }

    public boolean isFallback() {
        return status == IntegrationStatus.FALLBACK;
    }
}

