package org.example.gatewayservice.filter;

import org.example.gatewayservice.dto.auth.AuthValidationResponse;
import org.example.gatewayservice.security.GatewayHeaders;
import org.example.gatewayservice.security.RouteAccessPolicy;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@Component
public class RoleAuthorizationFilter implements GlobalFilter, Ordered {

    private final PublicEndpointMatcher publicEndpointMatcher;
    private final RouteAccessPolicy routeAccessPolicy;
    private final GatewayErrorResponseWriter errorResponseWriter;

    public RoleAuthorizationFilter(PublicEndpointMatcher publicEndpointMatcher,
                                   RouteAccessPolicy routeAccessPolicy,
                                   GatewayErrorResponseWriter errorResponseWriter) {
        this.publicEndpointMatcher = publicEndpointMatcher;
        this.routeAccessPolicy = routeAccessPolicy;
        this.errorResponseWriter = errorResponseWriter;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        if (publicEndpointMatcher.isPublic(exchange.getRequest())) {
            return chain.filter(exchange);
        }

        AuthValidationResponse authenticatedUser = exchange.getAttribute(
                ApiKeyAuthenticationFilter.AUTHENTICATED_USER_ATTRIBUTE
        );

        if (authenticatedUser == null) {
            return errorResponseWriter.write(exchange, HttpStatus.UNAUTHORIZED, "Authenticated user is missing");
        }

        String path = exchange.getRequest().getPath().pathWithinApplication().value();
        if (!routeAccessPolicy.isAllowed(exchange.getRequest().getMethod(), path, authenticatedUser.roles())) {
            return errorResponseWriter.write(exchange, HttpStatus.FORBIDDEN, "User is not allowed to access this route");
        }

        return chain.filter(withAuthenticatedHeaders(exchange, authenticatedUser));
    }

    @Override
    public int getOrder() {
        return -90;
    }

    private ServerWebExchange withAuthenticatedHeaders(ServerWebExchange exchange,
                                                       AuthValidationResponse authenticatedUser) {
        ServerHttpRequest request = exchange.getRequest()
                .mutate()
                .headers(headers -> {
                    headers.remove(GatewayHeaders.API_KEY);
                    headers.set(GatewayHeaders.AUTHENTICATED_USER, authenticatedUser.username());
                    headers.set(GatewayHeaders.AUTHENTICATED_USER_ID, authenticatedUser.userId().toString());
                    headers.set(GatewayHeaders.USER_ROLE, primaryRole(authenticatedUser.roles()));
                    if (!headers.containsKey(GatewayHeaders.REQUEST_ID)) {
                        headers.set(GatewayHeaders.REQUEST_ID, UUID.randomUUID().toString());
                    }
                })
                .build();

        return exchange.mutate().request(request).build();
    }

    private String primaryRole(List<String> roles) {
        if (roles.contains("ADMIN")) {
            return "ADMIN";
        }
        if (roles.contains("GUIDE")) {
            return "GUIDE";
        }
        if (roles.contains("GUEST")) {
            return "GUEST";
        }
        return roles.isEmpty() ? "" : roles.getFirst();
    }
}
