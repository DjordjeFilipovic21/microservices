package org.example.maintenanceservice.integration;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.maintenanceservice.client.AccommodationClient;
import org.example.maintenanceservice.dto.integration.RemoteAvailabilityStatusResponse;
import org.example.maintenanceservice.dto.integration.RemoteUnitPricePreviewResponse;
import org.example.maintenanceservice.dto.integration.RemoteUnitResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Slf4j
@Component
@RequiredArgsConstructor
public class AccommodationClientFacade {

    public static final String ACCOMMODATION_SERVICE_CIRCUIT_BREAKER = "accommodationServiceCircuitBreaker";
    public static final String ACCOMMODATION_SERVICE_RETRY = "accommodationServiceRetry";

    private final AccommodationClient accommodationClient;
    private final AccommodationClientResultFactory resultFactory;

    @Retry(name = ACCOMMODATION_SERVICE_RETRY, fallbackMethod = "fallbackUnitLookup")
    @CircuitBreaker(name = ACCOMMODATION_SERVICE_CIRCUIT_BREAKER, fallbackMethod = "fallbackUnitLookup")
    public AccommodationClientResult<RemoteUnitResponse> getUnit(Long unitId) {
        log.info("Calling accommodation-service for unit details. unitId={}", unitId);
        try {
            return resultFactory.success(unitId, accommodationClient.getUnitById(unitId));
        } catch (FeignException.NotFound exception) {
            log.warn("accommodation-service returned 404 for unit details. unitId={}", unitId);
            return resultFactory.notFound(unitId);
        }
    }

    @Retry(name = ACCOMMODATION_SERVICE_RETRY, fallbackMethod = "fallbackPricePreview")
    @CircuitBreaker(name = ACCOMMODATION_SERVICE_CIRCUIT_BREAKER, fallbackMethod = "fallbackPricePreview")
    public AccommodationClientResult<RemoteUnitPricePreviewResponse> getPricePreview(Long unitId,
                                                                                      LocalDate startDate,
                                                                                      LocalDate endDate) {
        log.info("Calling accommodation-service for price preview. unitId={} startDate={} endDate={}",
                unitId, startDate, endDate);
        try {
            return resultFactory.success(unitId, accommodationClient.getPricePreview(unitId, startDate, endDate));
        } catch (FeignException.NotFound exception) {
            log.warn("accommodation-service returned 404 for price preview. unitId={}", unitId);
            return resultFactory.notFound(unitId);
        }
    }

    @Retry(name = ACCOMMODATION_SERVICE_RETRY, fallbackMethod = "fallbackAvailabilityStatus")
    @CircuitBreaker(name = ACCOMMODATION_SERVICE_CIRCUIT_BREAKER, fallbackMethod = "fallbackAvailabilityStatus")
    public AccommodationClientResult<RemoteAvailabilityStatusResponse> getAvailabilityStatus(Long unitId, LocalDate date) {
        log.info("Calling accommodation-service for availability status. unitId={} date={}", unitId, date);
        try {
            return resultFactory.success(unitId, accommodationClient.getAvailabilityStatus(unitId, date));
        } catch (FeignException.NotFound exception) {
            log.warn("accommodation-service returned 404 for availability status. unitId={}", unitId);
            return resultFactory.notFound(unitId);
        }
    }

    private AccommodationClientResult<RemoteUnitResponse> fallbackUnitLookup(Long unitId, Throwable throwable) {
        log.warn("Fallback triggered for unit lookup. unitId={}", unitId, throwable);
        return resultFactory.serviceUnavailable(unitId, throwable);
    }

    private AccommodationClientResult<RemoteUnitPricePreviewResponse> fallbackPricePreview(Long unitId,
                                                                                            LocalDate startDate,
                                                                                            LocalDate endDate,
                                                                                            Throwable throwable) {
        log.warn("Fallback triggered for unit price preview. unitId={} startDate={} endDate={}",
                unitId, startDate, endDate, throwable);
        return resultFactory.serviceUnavailable(unitId, throwable);
    }

    private AccommodationClientResult<RemoteAvailabilityStatusResponse> fallbackAvailabilityStatus(Long unitId,
                                                                                                   LocalDate date,
                                                                                                   Throwable throwable) {
        log.warn("Fallback triggered for unit availability lookup. unitId={} date={}", unitId, date, throwable);
        return resultFactory.serviceUnavailable(unitId, throwable);
    }
}
