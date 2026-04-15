package org.example.gatewayservice.filter;

import org.example.gatewayservice.security.GatewayHeaders;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class ResponseHeadersFilter implements GlobalFilter, Ordered {

    private static final String ECO_STATUS_VALUE = "GATEWAY_PROCESSED";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long startedAt = System.nanoTime();

        exchange.getResponse().beforeCommit(() -> {
            long durationMs = (System.nanoTime() - startedAt) / 1_000_000;
            exchange.getResponse().getHeaders().set(
                    GatewayHeaders.GATEWAY_PROCESSING_TIME_MS,
                    Long.toString(durationMs)
            );
            exchange.getResponse().getHeaders().set(GatewayHeaders.ECO_SERVICE_STATUS, ECO_STATUS_VALUE);
            return Mono.empty();
        });

        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return -200;
    }
}
