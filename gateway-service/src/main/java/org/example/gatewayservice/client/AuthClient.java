package org.example.gatewayservice.client;

import org.example.gatewayservice.config.GatewayRouteProperties;
import org.example.gatewayservice.dto.auth.AuthValidationResponse;
import org.example.gatewayservice.exception.AuthServiceUnavailableException;
import org.example.gatewayservice.exception.GatewayAuthException;
import org.example.gatewayservice.exception.InvalidApiKeyException;
import org.example.gatewayservice.security.GatewayHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import reactor.core.publisher.Mono;

@Component
public class AuthClient {

    private final WebClient webClient;

    public AuthClient(WebClient.Builder webClientBuilder, GatewayRouteProperties properties) {
        this.webClient = webClientBuilder
                .baseUrl(properties.authServiceUrl())
                .build();
    }

    public Mono<AuthValidationResponse> validateApiKey(String apiKey) {
        return webClient.get()
                .uri("/api/v1/auth/validate")
                .header(GatewayHeaders.API_KEY, apiKey)
                .retrieve()
                .onStatus(status -> status == HttpStatus.UNAUTHORIZED,
                        response -> Mono.error(new InvalidApiKeyException("Invalid API key")))
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
                        response -> Mono.error(new AuthServiceUnavailableException(
                                "Auth service returned status " + response.statusCode().value()
                        )))
                .bodyToMono(AuthValidationResponse.class)
                .onErrorMap(WebClientRequestException.class,
                        exception -> new AuthServiceUnavailableException("Auth service is unavailable", exception))
                .onErrorMap(throwable -> !GatewayAuthException.isKnownAuthException(throwable),
                        throwable -> new AuthServiceUnavailableException("Auth service response could not be processed", throwable));
    }
}
