package org.example.accommodationservice.integration;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.accommodationservice.client.BookingClient;
import org.example.accommodationservice.dto.integration.RemoteUnitBookingSummaryResponse;
import org.example.accommodationservice.dto.integration.RemoteUnitOccupancyResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Slf4j
@Component
@RequiredArgsConstructor
public class BookingClientFacade {

    public static final String BOOKING_SERVICE_CIRCUIT_BREAKER = "bookingServiceCircuitBreaker";
    public static final String BOOKING_SERVICE_RETRY = "bookingServiceRetry";

    private final BookingClient bookingClient;
    private final BookingClientResultFactory resultFactory;

    @Retry(name = BOOKING_SERVICE_RETRY, fallbackMethod = "fallbackUnitSummary")
    @CircuitBreaker(name = BOOKING_SERVICE_CIRCUIT_BREAKER, fallbackMethod = "fallbackUnitSummary")
    public BookingClientResult<RemoteUnitBookingSummaryResponse> getUnitBookingSummary(Long unitId) {
        log.info("Calling booking-service for unit booking summary. unitId={}", unitId);
        try {
            return resultFactory.success(unitId, bookingClient.getUnitBookingSummary(unitId));
        } catch (FeignException.NotFound exception) {
            return resultFactory.notFound(unitId);
        }
    }

    @Retry(name = BOOKING_SERVICE_RETRY, fallbackMethod = "fallbackUnitOccupancy")
    @CircuitBreaker(name = BOOKING_SERVICE_CIRCUIT_BREAKER, fallbackMethod = "fallbackUnitOccupancy")
    public BookingClientResult<RemoteUnitOccupancyResponse> getUnitOccupancy(Long unitId, LocalDate date) {
        log.info("Calling booking-service for unit occupancy. unitId={} date={}", unitId, date);
        try {
            return resultFactory.success(unitId, bookingClient.getUnitOccupancy(unitId, date));
        } catch (FeignException.NotFound exception) {
            return resultFactory.notFound(unitId);
        }
    }

    private BookingClientResult<RemoteUnitBookingSummaryResponse> fallbackUnitSummary(Long unitId, Throwable throwable) {
        log.warn("Fallback triggered for unit booking summary. unitId={}", unitId, throwable);
        return resultFactory.serviceUnavailable(unitId, throwable);
    }

    private BookingClientResult<RemoteUnitOccupancyResponse> fallbackUnitOccupancy(Long unitId,
                                                                                   LocalDate date,
                                                                                   Throwable throwable) {
        log.warn("Fallback triggered for unit occupancy. unitId={} date={}", unitId, date, throwable);
        return resultFactory.serviceUnavailable(unitId, throwable);
    }
}
