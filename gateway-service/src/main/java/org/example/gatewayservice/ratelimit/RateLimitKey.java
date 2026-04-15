package org.example.gatewayservice.ratelimit;

public record RateLimitKey(
        String clientIp,
        Long userId
) {
}
