package org.example.advanturesservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.advanturesservice.dto.adventure.AdventureResponse;
import org.example.advanturesservice.dto.adventure.CategoryResponse;
import org.example.advanturesservice.dto.adventure.CreateAdventureRequest;
import org.example.advanturesservice.dto.adventure.CreateCategoryRequest;
import org.example.advanturesservice.dto.adventure.CreateReviewRequest;
import org.example.advanturesservice.dto.adventure.CreateTimeSlotRequest;
import org.example.advanturesservice.dto.adventure.GuideEligibilityResponse;
import org.example.advanturesservice.dto.adventure.ReserveSpotRequest;
import org.example.advanturesservice.dto.adventure.ReviewResponse;
import org.example.advanturesservice.dto.adventure.TimeSlotResponse;
import org.example.advanturesservice.dto.adventure.UpdateAdventureRequest;
import org.example.advanturesservice.entity.enums.AdventureDifficulty;
import org.example.advanturesservice.service.AdventureService;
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
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/adventures")
@RequiredArgsConstructor
public class AdventureController {

    private final AdventureService adventureService;

    @PostMapping("/categories")
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(@Valid @RequestBody CreateCategoryRequest request) {
        return adventureService.createCategory(request);
    }

    @GetMapping("/categories")
    public List<CategoryResponse> getCategories() {
        return adventureService.getAllCategories();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdventureResponse createAdventure(@Valid @RequestBody CreateAdventureRequest request) {
        return adventureService.createAdventure(request);
    }

    @GetMapping("/{id}")
    public AdventureResponse getAdventure(@PathVariable Long id) {
        return adventureService.getAdventure(id);
    }

    @GetMapping
    public List<AdventureResponse> search(
            @RequestParam(required = false) AdventureDifficulty difficulty,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) BigDecimal maxPrice
    ) {
        return adventureService.searchAdventures(difficulty, categoryId, maxPrice);
    }

    @GetMapping("/popular")
    public List<AdventureResponse> searchPopular(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDateTime,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime toDateTime,
            @RequestParam(required = false) Double minAverageRating
    ) {
        return adventureService.searchPopularAdventures(fromDateTime, toDateTime, minAverageRating);
    }

    @PutMapping("/{id}")
    public AdventureResponse updateAdventure(@PathVariable Long id, @Valid @RequestBody UpdateAdventureRequest request) {
        return adventureService.updateAdventure(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAdventure(@PathVariable Long id) {
        adventureService.deleteAdventure(id);
    }

    @PostMapping("/{adventureId}/time-slots")
    @ResponseStatus(HttpStatus.CREATED)
    public TimeSlotResponse addTimeSlot(@PathVariable Long adventureId, @Valid @RequestBody CreateTimeSlotRequest request) {
        return adventureService.addTimeSlot(adventureId, request);
    }

    @PostMapping("/time-slots/{slotId}/reserve")
    public TimeSlotResponse reserve(@PathVariable Long slotId, @Valid @RequestBody ReserveSpotRequest request) {
        return adventureService.reserveSpot(slotId, request);
    }

    @PostMapping("/{adventureId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse addReview(@PathVariable Long adventureId, @Valid @RequestBody CreateReviewRequest request) {
        return adventureService.addReview(adventureId, request);
    }

    @GetMapping("/{adventureId}/guide-eligibility/{guideId}")
    public GuideEligibilityResponse checkGuideEligibility(
            @PathVariable Long adventureId,
            @PathVariable Long guideId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate onDate
    ) {
        return adventureService.checkGuideEligibility(adventureId, guideId, onDate);
    }

}

