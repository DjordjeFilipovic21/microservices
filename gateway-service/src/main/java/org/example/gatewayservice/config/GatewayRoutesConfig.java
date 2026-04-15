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
                .route("maintenance-service-unit-logs", route -> route
                        .path("/api/v1/units/*/maintenance-logs", "/api/v1/units/*/maintenance-logs/**")
                        .uri(properties.maintenanceServiceUrl()))
                .route("accommodation-service-units", route -> route
                        .path("/api/v1/units/**")
                        .uri(properties.accommodationServiceUrl()))
                .route("accommodation-service-facilities", route -> route
                        .path("/api/v1/facilities/**")
                        .uri(properties.accommodationServiceUrl()))
                .route("accommodation-service-price-tiers", route -> route
                        .path("/api/v1/price-tiers/**")
                        .uri(properties.accommodationServiceUrl()))
                .route("accommodation-service-availability-blocks", route -> route
                        .path("/api/v1/availability-blocks/**")
                        .uri(properties.accommodationServiceUrl()))
                .route("maintenance-service-work-orders", route -> route
                        .path("/api/v1/work-orders/**")
                        .uri(properties.maintenanceServiceUrl()))
                .route("maintenance-service-workers", route -> route
                        .path("/api/v1/workers/**")
                        .uri(properties.maintenanceServiceUrl()))
                .route("maintenance-service-tasks", route -> route
                        .path("/api/v1/tasks/**")
                        .uri(properties.maintenanceServiceUrl()))
                .route("maintenance-service-integration", route -> route
                        .path("/api/v1/integration/**")
                        .uri(properties.maintenanceServiceUrl()))
                .route("adventures-service", route -> route
                        .path("/api/v1/adventures/**")
                        .uri(properties.adventuresServiceUrl()))
                .route("guides-service", route -> route
                        .path("/api/v1/guides/**")
                        .uri(properties.guidesServiceUrl()))
                .build();
    }
}
