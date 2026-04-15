package org.example.accommodationservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.accommodationservice.dto.accommodation.AvailabilityBlockResponse;
import org.example.accommodationservice.dto.accommodation.CreateAvailabilityBlockRequest;
import org.example.accommodationservice.service.AccommodationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/availability-blocks")
@RequiredArgsConstructor
@Tag(name = "Availability", description = "Endpointi za upravljanje blokiranim terminima.")
public class AvailabilityController {

    private final AccommodationService accommodationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create blocked interval", description = "Blokira zadati interval za jedinicu uz proveru preklapanja.")
    public AvailabilityBlockResponse createAvailabilityBlock(@Valid @RequestBody CreateAvailabilityBlockRequest request) {
        return accommodationService.createAvailabilityBlock(request);
    }
}
