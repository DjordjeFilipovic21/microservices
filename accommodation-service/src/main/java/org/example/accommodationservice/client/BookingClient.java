package org.example.accommodationservice.client;

import org.example.accommodationservice.dto.integration.RemoteUnitBookingSummaryResponse;
import org.example.accommodationservice.dto.integration.RemoteUnitOccupancyResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@FeignClient(name = "bookingClient", url = "${booking-service.base-url}")
public interface BookingClient {

    @GetMapping("/api/v1/bookings/internal/units/{unitId}/summary")
    RemoteUnitBookingSummaryResponse getUnitBookingSummary(@PathVariable("unitId") Long unitId);

    @GetMapping("/api/v1/bookings/internal/units/{unitId}/occupancy")
    RemoteUnitOccupancyResponse getUnitOccupancy(@PathVariable("unitId") Long unitId,
                                                 @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date);
}
