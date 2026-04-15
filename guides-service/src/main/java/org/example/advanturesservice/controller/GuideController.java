package org.example.advanturesservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.advanturesservice.dto.guide.AddGuideLanguageRequest;
import org.example.advanturesservice.dto.guide.CertificationResponse;
import org.example.advanturesservice.dto.guide.CreateCertificationRequest;
import org.example.advanturesservice.dto.guide.CreateGuideRequest;
import org.example.advanturesservice.dto.guide.CreateLanguageRequest;
import org.example.advanturesservice.dto.guide.GuideLanguageResponse;
import org.example.advanturesservice.dto.guide.GuideResponse;
import org.example.advanturesservice.dto.guide.LanguageResponse;
import org.example.advanturesservice.dto.guide.UpdateGuideRequest;
import org.example.advanturesservice.service.GuideService;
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
@RequestMapping("/api/v1/guides")
@RequiredArgsConstructor
public class GuideController {

    private final GuideService guideService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GuideResponse createGuide(@Valid @RequestBody CreateGuideRequest request) {
        return guideService.createGuide(request);
    }

    @GetMapping("/{id}")
    public GuideResponse getGuide(@PathVariable Long id) {
        return guideService.getGuide(id);
    }

    @GetMapping
    public List<GuideResponse> searchGuides(
            @RequestParam(required = false) String language,
            @RequestParam(required = false) BigDecimal minRating
    ) {
        return guideService.searchGuides(language, minRating);
    }

    @GetMapping("/certified")
    public List<GuideResponse> searchCertifiedGuides(
            @RequestParam String language,
            @RequestParam(required = false) BigDecimal minRating,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate onDate
    ) {
        return guideService.searchCertifiedGuides(language, minRating, onDate);
    }

    @PutMapping("/{id}")
    public GuideResponse updateGuide(@PathVariable Long id, @Valid @RequestBody UpdateGuideRequest request) {
        return guideService.updateGuide(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGuide(@PathVariable Long id) {
        guideService.deleteGuide(id);
    }

    @PostMapping("/languages")
    @ResponseStatus(HttpStatus.CREATED)
    public LanguageResponse createLanguage(@Valid @RequestBody CreateLanguageRequest request) {
        return guideService.createLanguage(request);
    }

    @GetMapping("/languages")
    public List<LanguageResponse> getLanguages() {
        return guideService.getLanguages();
    }

    @PostMapping("/{guideId}/languages")
    @ResponseStatus(HttpStatus.CREATED)
    public void addGuideLanguage(
            @PathVariable Long guideId,
            @Valid @RequestBody AddGuideLanguageRequest request
    ) {
        guideService.addLanguageToGuide(guideId, request);
    }

    @GetMapping("/{guideId}/languages")
    public List<GuideLanguageResponse> getGuideLanguages(@PathVariable Long guideId) {
        return guideService.getGuideLanguages(guideId);
    }

    @PostMapping("/{guideId}/certifications")
    @ResponseStatus(HttpStatus.CREATED)
    public CertificationResponse addCertification(
            @PathVariable Long guideId,
            @Valid @RequestBody CreateCertificationRequest request
    ) {
        return guideService.addCertification(guideId, request);
    }

    @GetMapping("/{guideId}/certifications/active")
    public List<CertificationResponse> getActiveCertifications(
            @PathVariable Long guideId,
            @RequestParam(required = false) LocalDate onDate
    ) {
        return guideService.getActiveCertifications(guideId, onDate);
    }
}

