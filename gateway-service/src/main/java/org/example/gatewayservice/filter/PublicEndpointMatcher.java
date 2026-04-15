package org.example.gatewayservice.filter;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class PublicEndpointMatcher {

    private static final Set<String> EXACT_PUBLIC_PATHS = Set.of(
            "/api/v1/system/status",
            "/swagger-ui.html",
            "/api-docs"
    );

    private static final Set<String> PUBLIC_PATH_PREFIXES = Set.of(
            "/actuator",
            "/swagger-ui",
            "/api-docs/",
            "/webjars"
    );

    public boolean isPublic(ServerHttpRequest request) {
        String path = request.getPath().pathWithinApplication().value();

        if (EXACT_PUBLIC_PATHS.contains(path)) {
            return true;
        }

        return PUBLIC_PATH_PREFIXES.stream().anyMatch(path::startsWith);
    }
}
