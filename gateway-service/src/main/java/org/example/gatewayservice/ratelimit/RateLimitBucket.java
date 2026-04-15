package org.example.gatewayservice.ratelimit;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

public class RateLimitBucket {

    private final AtomicInteger requestCount = new AtomicInteger(0);
    private volatile Instant windowStartedAt;

    public RateLimitBucket(Instant windowStartedAt) {
        this.windowStartedAt = windowStartedAt;
    }

    public synchronized boolean tryConsume(Instant now, int maxRequests, long windowSeconds) {
        if (windowStartedAt.plusSeconds(windowSeconds).isBefore(now)) {
            windowStartedAt = now;
            requestCount.set(0);
        }

        return requestCount.incrementAndGet() <= maxRequests;
    }
}
