package org.example.advanturesservice.controller;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/integration/monitoring")
@RequiredArgsConstructor
public class IntegrationMonitoringController {

    private final CircuitBreakerRegistry circuitBreakerRegistry;

    @GetMapping("/circuit-breakers")
    public List<CircuitBreakerStateResponse> circuitBreakers() {
        return circuitBreakerRegistry.getAllCircuitBreakers()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/circuit-breaker")
    public CircuitBreakerStateResponse guidesCircuitBreaker() {
        return toResponse(circuitBreakerRegistry.circuitBreaker("guidesService"));
    }

    private CircuitBreakerStateResponse toResponse(CircuitBreaker circuitBreaker) {
        CircuitBreaker.Metrics metrics = circuitBreaker.getMetrics();
        return CircuitBreakerStateResponse.builder()
                .name(circuitBreaker.getName())
                .state(circuitBreaker.getState().name())
                .failureRate(metrics.getFailureRate())
                .numberOfFailedCalls(metrics.getNumberOfFailedCalls())
                .numberOfSuccessfulCalls(metrics.getNumberOfSuccessfulCalls())
                .numberOfBufferedCalls(metrics.getNumberOfBufferedCalls())
                .build();
    }
}

