package org.example.gatewayservice.ratelimit;

import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

@Component
public class CriticalRouteMatcher {

    public boolean isCritical(ServerWebExchange exchange) {
        if (!HttpMethod.POST.matches(exchange.getRequest().getMethod().name())) {
            return false;
        }

        String path = exchange.getRequest().getPath().pathWithinApplication().value();
        return path.equals("/api/v1/bookings")
                || path.startsWith("/api/v1/bookings/")
                || path.equals("/api/v1/invoices")
                || path.startsWith("/api/v1/invoices/");
    }
}
