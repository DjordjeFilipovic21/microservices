package org.example.accommodationservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.accommodationservice.dto.accommodation.CreateUnitRequest;
import org.example.accommodationservice.dto.accommodation.UnitPricePreviewResponse;
import org.example.accommodationservice.dto.accommodation.UnitResponse;
import org.example.accommodationservice.dto.accommodation.UnitAvailabilityStatusResponse;
import org.example.accommodationservice.dto.accommodation.UnitFacilitySummaryResponse;
import org.example.accommodationservice.dto.accommodation.UpdateUnitRequest;
import org.example.accommodationservice.entity.enums.UnitType;
import org.example.accommodationservice.service.AccommodationService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/units")
@RequiredArgsConstructor
@Tag(name = "Units", description = "Endpointi za upravljanje smeštajnim jedinicama i obračun cena.")
public class UnitController {

    private final AccommodationService accommodationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create unit", description = "Kreira novu smeštajnu jedinicu sa adresom i sadržajima.")
    public UnitResponse createUnit(@Valid @RequestBody CreateUnitRequest request) {
        return accommodationService.createUnit(request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get unit by id", description = "Vraća detalje jedne smeštajne jedinice.")
    public UnitResponse getUnitById(@PathVariable Long id) {
        return accommodationService.getUnitById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update unit", description = "Menja osnovne podatke smeštajne jedinice.")
    public UnitResponse updateUnit(@PathVariable Long id, @Valid @RequestBody UpdateUnitRequest request) {
        return accommodationService.updateUnit(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete unit", description = "Briše smeštajnu jedinicu i povezane zavisne podatke.")
    public void deleteUnit(@PathVariable Long id) {
        accommodationService.deleteUnit(id);
    }

    @GetMapping("/search")
    @Operation(summary = "Search units", description = "Pretražuje jedinice po gradu, tipu i cenovnom opsegu.")
    public List<UnitResponse> searchUnits(@RequestParam(required = false) String city,
                                          @RequestParam(required = false) UnitType type,
                                          @RequestParam(required = false) BigDecimal minPrice,
                                          @RequestParam(required = false) BigDecimal maxPrice) {
        return accommodationService.searchUnits(city, type, minPrice, maxPrice);
    }

    @GetMapping("/{id}/price-preview")
    @Operation(summary = "Calculate price preview", description = "Računa cenu za zadati interval na osnovu sezonskog cenovnika i sadržaja.")
    public UnitPricePreviewResponse calculatePricePreview(@PathVariable Long id,
                                                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return accommodationService.calculatePricePreview(id, startDate, endDate);
    }

    @GetMapping("/{id}/availability-status")
    @Operation(summary = "Check availability status", description = "Vraća da li je jedinica blokirana za konkretan datum.")
    public UnitAvailabilityStatusResponse getAvailabilityStatus(@PathVariable Long id,
                                                                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return accommodationService.getAvailabilityStatus(id, date);
    }

    @GetMapping("/facility-summary")
    @Operation(summary = "Get facility summary", description = "Agregira broj sadržaja i ukupnu doplatu po smeštajnoj jedinici.")
    public List<UnitFacilitySummaryResponse> getFacilitySummary() {
        return accommodationService.getFacilitySummary();
    }
}
