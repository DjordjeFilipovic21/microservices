package org.example.accommodationservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.accommodationservice.dto.accommodation.CreatePriceTierRequest;
import org.example.accommodationservice.dto.accommodation.PriceTierResponse;
import org.example.accommodationservice.service.AccommodationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/price-tiers")
@RequiredArgsConstructor
@Tag(name = "Price tiers", description = "Endpointi za upravljanje sezonskim cenama.")
public class PricingController {

    private final AccommodationService accommodationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create price tier", description = "Kreira novi sezonski cenovni interval za smeštajnu jedinicu.")
    public PriceTierResponse createPriceTier(@Valid @RequestBody CreatePriceTierRequest request) {
        return accommodationService.createPriceTier(request);
    }
}
