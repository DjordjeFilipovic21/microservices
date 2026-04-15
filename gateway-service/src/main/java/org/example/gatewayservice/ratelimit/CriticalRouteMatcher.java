package org.example.gatewayservice.ratelimit;

import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;

@Component
public class CriticalRouteMatcher {

    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    public boolean isCritical(ServerWebExchange exchange) {
        if (!HttpMethod.POST.matches(exchange.getRequest().getMethod().name())) {
            return false;
        }

        String path = exchange.getRequest().getPath().pathWithinApplication().value();
        return PATH_MATCHER.match("/api/v1/bookings/**", path)
                || PATH_MATCHER.match("/api/v1/invoices/**", path)
                || PATH_MATCHER.match("/api/v1/adventures/time-slots/*/reserve", path)
                || PATH_MATCHER.match("/api/v1/adventures/*/reviews", path)
                || PATH_MATCHER.match("/api/v1/work-orders/**", path);
    }
}
