package org.example.maintenanceservice.integration;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.maintenanceservice.dto.integration.CircuitBreakerSnapshotResponse;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CircuitBreakerMonitoringFacade {

    private final CircuitBreakerRegistry circuitBreakerRegistry;

    @PostConstruct
    void subscribeToEvents() {
        CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker(AccommodationClientFacade.ACCOMMODATION_SERVICE_CIRCUIT_BREAKER);
        circuitBreaker.getEventPublisher()
                .onStateTransition(event -> log.info("Circuit breaker state transition: {}", event))
                .onError(event -> log.warn("Circuit breaker recorded error: {}", event))
                .onCallNotPermitted(event -> log.warn("Circuit breaker rejected a call: {}", event));
    }

    public CircuitBreakerSnapshotResponse getSnapshot() {
        CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker(AccommodationClientFacade.ACCOMMODATION_SERVICE_CIRCUIT_BREAKER);
        CircuitBreaker.Metrics metrics = circuitBreaker.getMetrics();

        return CircuitBreakerSnapshotResponse.builder()
                .circuitBreakerName(circuitBreaker.getName())
                .state(circuitBreaker.getState().name())
                .failureRate(metrics.getFailureRate())
                .numberOfBufferedCalls(metrics.getNumberOfBufferedCalls())
                .numberOfFailedCalls(metrics.getNumberOfFailedCalls())
                .numberOfNotPermittedCalls(metrics.getNumberOfNotPermittedCalls())
                .build();
    }
}
