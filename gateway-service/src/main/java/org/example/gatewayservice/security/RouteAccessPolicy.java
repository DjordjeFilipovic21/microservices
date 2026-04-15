package org.example.gatewayservice.security;

import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.util.List;
import java.util.Set;

@Component
public class RouteAccessPolicy {

    private static final String ADMIN = "ADMIN";
    private static final String GUEST = "GUEST";
    private static final String GUIDE = "GUIDE";
    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    private final List<RouteRule> rules = List.of(
            new RouteRule(HttpMethod.POST, "/api/v1/adventures/time-slots/*/reserve", Set.of(GUEST)),
            new RouteRule(HttpMethod.POST, "/api/v1/adventures/*/reviews", Set.of(GUEST)),

            new RouteRule(HttpMethod.GET, "/api/v1/bookings/**", Set.of(GUEST, GUIDE)),
            new RouteRule(HttpMethod.POST, "/api/v1/bookings/**", Set.of(GUEST)),
            new RouteRule(HttpMethod.GET, "/api/v1/guests/**", Set.of(GUEST, GUIDE)),
            new RouteRule(HttpMethod.GET, "/api/v1/cancellation-policies/**", Set.of(GUEST, GUIDE)),

            new RouteRule(HttpMethod.GET, "/api/v1/units/**", Set.of(GUEST, GUIDE)),
            new RouteRule(HttpMethod.GET, "/api/v1/facilities/**", Set.of(GUEST, GUIDE)),

            new RouteRule(HttpMethod.GET, "/api/v1/adventures/**", Set.of(GUEST, GUIDE)),
            new RouteRule(HttpMethod.POST, "/api/v1/adventures/**", Set.of(GUIDE)),
            new RouteRule(HttpMethod.PUT, "/api/v1/adventures/**", Set.of(GUIDE)),
            new RouteRule(HttpMethod.DELETE, "/api/v1/adventures/**", Set.of(GUIDE)),

            new RouteRule(HttpMethod.GET, "/api/v1/guides/**", Set.of(GUEST, GUIDE)),
            new RouteRule(HttpMethod.POST, "/api/v1/guides/**", Set.of(GUIDE)),
            new RouteRule(HttpMethod.PUT, "/api/v1/guides/**", Set.of(GUIDE)),
            new RouteRule(HttpMethod.DELETE, "/api/v1/guides/**", Set.of(GUIDE))
    );

    public boolean isAllowed(HttpMethod method, String path, List<String> userRoles) {
        if (userRoles == null || userRoles.isEmpty()) {
            return false;
        }

        if (userRoles.contains(ADMIN)) {
            return true;
        }

        return rules.stream()
                .filter(rule -> rule.matches(method, path))
                .findFirst()
                .map(rule -> rule.allowedRoles().stream().anyMatch(userRoles::contains))
                .orElse(false);
    }

    private record RouteRule(HttpMethod method, String pathPattern, Set<String> allowedRoles) {

        private boolean matches(HttpMethod requestMethod, String requestPath) {
            return method.matches(requestMethod.name()) && PATH_MATCHER.match(pathPattern, requestPath);
        }
    }
}
