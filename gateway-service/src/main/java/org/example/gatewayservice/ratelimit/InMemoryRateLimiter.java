package org.example.gatewayservice.ratelimit;

import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Component
public class InMemoryRateLimiter {

    private static final int MAX_REQUESTS = 5;
    private static final long WINDOW_SECONDS = 60;

    private final Clock clock;
    private final ConcurrentMap<RateLimitKey, RateLimitBucket> buckets = new ConcurrentHashMap<>();

    public InMemoryRateLimiter() {
        this(Clock.systemUTC());
    }

    InMemoryRateLimiter(Clock clock) {
        this.clock = clock;
    }

    public boolean tryConsume(RateLimitKey key) {
        Instant now = Instant.now(clock);
        RateLimitBucket bucket = buckets.computeIfAbsent(key, ignored -> new RateLimitBucket(now));
        return bucket.tryConsume(now, MAX_REQUESTS, WINDOW_SECONDS);
    }
}
