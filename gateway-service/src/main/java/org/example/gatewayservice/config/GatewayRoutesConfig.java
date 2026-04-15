package org.example.gatewayservice.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder, GatewayRouteProperties properties) {
        return builder.routes()
                .route("booking-service-bookings", route -> route
                        .path("/api/v1/bookings/**")
                        .uri(properties.bookingServiceUrl()))
                .route("booking-service-guests", route -> route
                        .path("/api/v1/guests/**")
                        .uri(properties.bookingServiceUrl()))
                .route("booking-service-cancellation-policies", route -> route
                        .path("/api/v1/cancellation-policies/**")
                        .uri(properties.bookingServiceUrl()))
                .route("finance-service-invoices", route -> route
                        .path("/api/v1/invoices/**")
                        .uri(properties.financeServiceUrl()))
                .route("finance-service-payment-methods", route -> route
                        .path("/api/v1/payment-methods/**")
                        .uri(properties.financeServiceUrl()))
                .route("finance-service-tax-rates", route -> route
                        .path("/api/v1/tax-rates/**")
                        .uri(properties.financeServiceUrl()))
                .build();
    }
}
