package org.example.accommodationservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.accommodationservice.dto.accommodation.CreateFacilityRequest;
import org.example.accommodationservice.dto.accommodation.FacilityResponse;
import org.example.accommodationservice.service.AccommodationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/facilities")
@RequiredArgsConstructor
@Tag(name = "Facilities", description = "Endpointi za katalog sadržaja smeštaja.")
public class FacilityController {

    private final AccommodationService accommodationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create facility", description = "Dodaje novi sadržaj koji može biti povezan sa više jedinica.")
    public FacilityResponse createFacility(@Valid @RequestBody CreateFacilityRequest request) {
        return accommodationService.createFacility(request);
    }

    @GetMapping
    @Operation(summary = "List facilities", description = "Vraća sve dostupne sadržaje.")
    public List<FacilityResponse> getFacilities() {
        return accommodationService.getFacilities();
    }
}
