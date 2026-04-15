package org.example.maintenanceservice.client;

import org.example.maintenanceservice.dto.integration.RemoteAvailabilityStatusResponse;
import org.example.maintenanceservice.dto.integration.RemoteUnitPricePreviewResponse;
import org.example.maintenanceservice.dto.integration.RemoteUnitResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@FeignClient(name = "accommodationClient", url = "${accommodation-service.base-url}")
public interface AccommodationClient {

    @GetMapping("/api/v1/units/{id}")
    RemoteUnitResponse getUnitById(@PathVariable("id") Long id);

    @GetMapping("/api/v1/units/{id}/price-preview")
    RemoteUnitPricePreviewResponse getPricePreview(@PathVariable("id") Long id,
                                                   @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                   @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate);

    @GetMapping("/api/v1/units/{id}/availability-status")
    RemoteAvailabilityStatusResponse getAvailabilityStatus(@PathVariable("id") Long id,
                                                           @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date);
}
