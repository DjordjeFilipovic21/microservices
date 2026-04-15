package org.example.gatewayservice.filter;

import org.example.gatewayservice.dto.auth.AuthValidationResponse;
import org.example.gatewayservice.ratelimit.CriticalRouteMatcher;
import org.example.gatewayservice.ratelimit.InMemoryRateLimiter;
import org.example.gatewayservice.ratelimit.RateLimitKey;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.InetSocketAddress;

@Component
public class RateLimitFilter implements GlobalFilter, Ordered {

    private static final String UNKNOWN_IP = "unknown";

    private final PublicEndpointMatcher publicEndpointMatcher;
    private final CriticalRouteMatcher criticalRouteMatcher;
    private final InMemoryRateLimiter rateLimiter;
    private final GatewayErrorResponseWriter errorResponseWriter;

    public RateLimitFilter(PublicEndpointMatcher publicEndpointMatcher,
                           CriticalRouteMatcher criticalRouteMatcher,
                           InMemoryRateLimiter rateLimiter,
                           GatewayErrorResponseWriter errorResponseWriter) {
        this.publicEndpointMatcher = publicEndpointMatcher;
        this.criticalRouteMatcher = criticalRouteMatcher;
        this.rateLimiter = rateLimiter;
        this.errorResponseWriter = errorResponseWriter;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        if (publicEndpointMatcher.isPublic(exchange.getRequest()) || !criticalRouteMatcher.isCritical(exchange)) {
            return chain.filter(exchange);
        }

        AuthValidationResponse authenticatedUser = exchange.getAttribute(
                ApiKeyAuthenticationFilter.AUTHENTICATED_USER_ATTRIBUTE
        );

        if (authenticatedUser == null) {
            return errorResponseWriter.write(exchange, HttpStatus.UNAUTHORIZED, "Authenticated user is missing");
        }

        RateLimitKey key = new RateLimitKey(resolveClientIp(exchange), authenticatedUser.userId());
        if (!rateLimiter.tryConsume(key)) {
            return errorResponseWriter.write(exchange, HttpStatus.TOO_MANY_REQUESTS, "Too many requests");
        }

        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return -80;
    }

    private String resolveClientIp(ServerWebExchange exchange) {
        InetSocketAddress remoteAddress = exchange.getRequest().getRemoteAddress();
        if (remoteAddress == null || remoteAddress.getAddress() == null) {
            return UNKNOWN_IP;
        }

        return remoteAddress.getAddress().getHostAddress();
    }
}
