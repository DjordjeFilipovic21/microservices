package org.example.advanturesservice.controller;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CircuitBreakerStateResponse {
    String name;
    String state;
    float failureRate;
    int numberOfFailedCalls;
    int numberOfSuccessfulCalls;
    int numberOfBufferedCalls;
}

