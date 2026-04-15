package org.example.maintenanceservice.dto.integration;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@Schema(description = "Pregled stanja circuit breaker-a i osnovnih metrika.")
public class CircuitBreakerSnapshotResponse {
    String circuitBreakerName;
    String state;
    float failureRate;
    long numberOfBufferedCalls;
    long numberOfFailedCalls;
    long numberOfNotPermittedCalls;
}
