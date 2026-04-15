package org.example.gatewayservice.filter;

import org.example.gatewayservice.client.AuthClient;
import org.example.gatewayservice.dto.auth.AuthValidationResponse;
import org.example.gatewayservice.exception.AuthServiceUnavailableException;
import org.example.gatewayservice.exception.InvalidApiKeyException;
import org.example.gatewayservice.security.GatewayHeaders;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class ApiKeyAuthenticationFilter implements GlobalFilter, Ordered {

    public static final String AUTHENTICATED_USER_ATTRIBUTE = "authenticatedUser";

    private final AuthClient authClient;
    private final PublicEndpointMatcher publicEndpointMatcher;
    private final GatewayErrorResponseWriter errorResponseWriter;

    public ApiKeyAuthenticationFilter(AuthClient authClient,
                                      PublicEndpointMatcher publicEndpointMatcher,
                                      GatewayErrorResponseWriter errorResponseWriter) {
        this.authClient = authClient;
        this.publicEndpointMatcher = publicEndpointMatcher;
        this.errorResponseWriter = errorResponseWriter;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        if (publicEndpointMatcher.isPublic(exchange.getRequest())) {
            return chain.filter(exchange);
        }

        String apiKey = exchange.getRequest().getHeaders().getFirst(GatewayHeaders.API_KEY);
        if (!StringUtils.hasText(apiKey)) {
            return errorResponseWriter.write(exchange, HttpStatus.UNAUTHORIZED, "Missing X-API-KEY header");
        }

        return authClient.validateApiKey(apiKey)
                .flatMap(authenticatedUser -> continueWithAuthenticatedUser(exchange, chain, authenticatedUser))
                .onErrorResume(InvalidApiKeyException.class,
                        exception -> errorResponseWriter.write(exchange, HttpStatus.UNAUTHORIZED, exception.getMessage()))
                .onErrorResume(AuthServiceUnavailableException.class,
                        exception -> errorResponseWriter.write(exchange, HttpStatus.SERVICE_UNAVAILABLE, exception.getMessage()));
    }

    @Override
    public int getOrder() {
        return -100;
    }

    private Mono<Void> continueWithAuthenticatedUser(ServerWebExchange exchange,
                                                     GatewayFilterChain chain,
                                                     AuthValidationResponse authenticatedUser) {
        exchange.getAttributes().put(AUTHENTICATED_USER_ATTRIBUTE, authenticatedUser);
        return chain.filter(exchange);
    }
}
