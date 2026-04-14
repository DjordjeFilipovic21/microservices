package org.example.maintenanceservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.maintenanceservice.dto.integration.CircuitBreakerSnapshotResponse;
import org.example.maintenanceservice.dto.integration.RemoteAvailabilityStatusResponse;
import org.example.maintenanceservice.dto.integration.RemoteUnitPricePreviewResponse;
import org.example.maintenanceservice.dto.integration.RemoteUnitResponse;
import org.example.maintenanceservice.integration.AccommodationClientFacade;
import org.example.maintenanceservice.integration.AccommodationClientResult;
import org.example.maintenanceservice.integration.CircuitBreakerMonitoringFacade;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/integration")
@RequiredArgsConstructor
@Tag(name = "Integration monitoring", description = "Endpointi za praćenje inter-servisne komunikacije i stanja osigurača.")
public class IntegrationMonitoringController {

    private final AccommodationClientFacade accommodationClientFacade;
    private final CircuitBreakerMonitoringFacade circuitBreakerMonitoringFacade;

    @GetMapping("/units/{unitId}")
    @Operation(summary = "Call remote unit endpoint", description = "Direktno poziva accommodation-service i vraća rezultat sa fallback statusom.")
    public AccommodationClientResult<RemoteUnitResponse> getRemoteUnit(@PathVariable Long unitId) {
        return accommodationClientFacade.getUnit(unitId);
    }

    @GetMapping("/units/{unitId}/availability-status")
    @Operation(summary = "Call remote availability endpoint", description = "Direktno poziva availability endpoint accommodation servisa.")
    public AccommodationClientResult<RemoteAvailabilityStatusResponse> getRemoteAvailabilityStatus(
            @PathVariable Long unitId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return accommodationClientFacade.getAvailabilityStatus(unitId, date);
    }

    @GetMapping("/units/{unitId}/price-preview")
    @Operation(summary = "Call remote price preview endpoint", description = "Direktno poziva price-preview endpoint accommodation servisa.")
    public AccommodationClientResult<RemoteUnitPricePreviewResponse> getRemotePricePreview(
            @PathVariable Long unitId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return accommodationClientFacade.getPricePreview(unitId, startDate, endDate);
    }

    @GetMapping("/circuit-breaker")
    @Operation(summary = "Get circuit breaker snapshot", description = "Vraća trenutno stanje circuit breaker-a i osnovne metrike.")
    public CircuitBreakerSnapshotResponse getCircuitBreakerSnapshot() {
        return circuitBreakerMonitoringFacade.getSnapshot();
    }
}
