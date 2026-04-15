package org.example.advanturesservice.service;

import lombok.RequiredArgsConstructor;
import org.example.advanturesservice.client.dto.RemoteCertificationResponse;
import org.example.advanturesservice.client.dto.RemoteGuideLanguageResponse;
import org.example.advanturesservice.client.dto.RemoteGuideResponse;
import org.example.advanturesservice.dto.adventure.AdventureRatingResponse;
import org.example.advanturesservice.dto.adventure.AdventureResponse;
import org.example.advanturesservice.dto.adventure.CategoryResponse;
import org.example.advanturesservice.dto.adventure.CreateAdventureRequest;
import org.example.advanturesservice.dto.adventure.CreateCategoryRequest;
import org.example.advanturesservice.dto.adventure.CreateGearRequirementRequest;
import org.example.advanturesservice.dto.adventure.CreateReviewRequest;
import org.example.advanturesservice.dto.adventure.CreateTimeSlotRequest;
import org.example.advanturesservice.dto.adventure.GearRequirementResponse;
import org.example.advanturesservice.dto.adventure.GuideEligibilityResponse;
import org.example.advanturesservice.dto.adventure.ReserveSpotRequest;
import org.example.advanturesservice.dto.adventure.ReviewResponse;
import org.example.advanturesservice.dto.adventure.TimeSlotResponse;
import org.example.advanturesservice.dto.adventure.UpdateAdventureRequest;
import org.example.advanturesservice.entity.Adventure;
import org.example.advanturesservice.entity.AdventureCategory;
import org.example.advanturesservice.entity.AdventureReview;
import org.example.advanturesservice.entity.GearRequirement;
import org.example.advanturesservice.entity.TimeSlot;
import org.example.advanturesservice.entity.enums.AdventureDifficulty;
import org.example.advanturesservice.exception.BadRequestException;
import org.example.advanturesservice.exception.ResourceNotFoundException;
import org.example.advanturesservice.mapper.AdventureMapper;
import org.example.advanturesservice.integration.GuidesClientFacade;
import org.example.advanturesservice.integration.GuidesClientResult;
import org.example.advanturesservice.repository.AdventureCategoryRepository;
import org.example.advanturesservice.repository.AdventureRepository;
import org.example.advanturesservice.repository.AdventureReviewRepository;
import org.example.advanturesservice.repository.GearRequirementRepository;
import org.example.advanturesservice.repository.TimeSlotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdventureService {

    private final AdventureRepository adventureRepository;
    private final AdventureCategoryRepository categoryRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final GearRequirementRepository gearRequirementRepository;
    private final AdventureReviewRepository reviewRepository;
    private final GuidesClientFacade guidesClientFacade;
    private final AdventureMapper adventureMapper;

    @Transactional
    public CategoryResponse createCategory(CreateCategoryRequest request) {
        String name = request.getName().trim();
        categoryRepository.findByNameIgnoreCase(name)
                .ifPresent(existing -> {
                    throw new BadRequestException("Category with name '" + name + "' already exists.");
                });

        AdventureCategory category = AdventureCategory.builder()
                .name(name)
                .description(request.getDescription().trim())
                .build();

        return adventureMapper.toResponse(categoryRepository.save(category));
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(adventureMapper::toResponse).toList();
    }

    @Transactional
    public AdventureResponse createAdventure(CreateAdventureRequest request) {
        AdventureCategory category = findCategory(request.getCategoryId());

        Adventure adventure = Adventure.builder()
                .title(request.getTitle().trim())
                .description(request.getDescription().trim())
                .difficulty(request.getDifficulty())
                .basePrice(request.getBasePrice())
                .category(category)
                .build();

        return adventureMapper.toResponse(adventureRepository.save(adventure));
    }

    @Transactional(readOnly = true)
    public AdventureResponse getAdventure(Long id) {
        return adventureMapper.toResponse(findAdventure(id));
    }

    @Transactional(readOnly = true)
    public List<AdventureResponse> searchAdventures(AdventureDifficulty difficulty, Long categoryId, BigDecimal maxPrice) {
        return adventureRepository.search(difficulty, categoryId, maxPrice)
                .stream()
                .map(adventureMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AdventureResponse> searchPopularAdventures(LocalDateTime fromDateTime,
                                                           LocalDateTime toDateTime,
                                                           Double minAverageRating) {
        validateDateTimeRange(fromDateTime, toDateTime);

        return adventureRepository.findPopularAdventures(fromDateTime, toDateTime, minAverageRating)
                .stream()
                .map(adventureMapper::toResponse)
                .toList();
    }

    @Transactional
    public AdventureResponse updateAdventure(Long id, UpdateAdventureRequest request) {
        Adventure adventure = findAdventure(id);
        AdventureCategory category = findCategory(request.getCategoryId());

        adventure.setTitle(request.getTitle().trim());
        adventure.setDescription(request.getDescription().trim());
        adventure.setDifficulty(request.getDifficulty());
        adventure.setBasePrice(request.getBasePrice());
        adventure.setCategory(category);

        return adventureMapper.toResponse(adventure);
    }

    @Transactional
    public void deleteAdventure(Long id) {
        Adventure adventure = findAdventure(id);
        adventureRepository.delete(adventure);
    }

    @Transactional
    public TimeSlotResponse addTimeSlot(Long adventureId, CreateTimeSlotRequest request) {
        Adventure adventure = findAdventure(adventureId);
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new BadRequestException("End time must be after start time.");
        }

        TimeSlot slot = TimeSlot.builder()
                .adventure(adventure)
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .maxParticipants(request.getMaxParticipants())
                .bookedParticipants(0)
                .build();

        return adventureMapper.toResponse(timeSlotRepository.save(slot));
    }

    @Transactional
    public TimeSlotResponse reserveSpot(Long slotId, ReserveSpotRequest request) {
        TimeSlot slot = timeSlotRepository.findById(slotId)
                .orElseThrow(() -> new ResourceNotFoundException("Time slot with id " + slotId + " was not found."));

        int available = slot.getMaxParticipants() - slot.getBookedParticipants();
        if (request.getParticipants() > available) {
            throw new BadRequestException("Not enough available spots. Requested: " + request.getParticipants() + ", available: " + available + ".");
        }

        // Core capacity calculation required by project spec.
        slot.setBookedParticipants(slot.getBookedParticipants() + request.getParticipants());
        return adventureMapper.toResponse(slot);
    }

    @Transactional(readOnly = true)
    public List<TimeSlotResponse> getSlots(Long adventureId, LocalDateTime from, LocalDateTime to) {
        return timeSlotRepository
                .findByAdventureIdAndStartTimeGreaterThanEqualAndEndTimeLessThanEqual(adventureId, from, to)
                .stream()
                .map(adventureMapper::toResponse)
                .toList();
    }

    @Transactional
    public GearRequirementResponse addGearRequirement(Long adventureId, CreateGearRequirementRequest request) {
        Adventure adventure = findAdventure(adventureId);

        GearRequirement requirement = GearRequirement.builder()
                .adventure(adventure)
                .itemName(request.getItemName().trim())
                .mandatory(request.getMandatory())
                .build();

        return adventureMapper.toResponse(gearRequirementRepository.save(requirement));
    }

    @Transactional(readOnly = true)
    public List<GearRequirementResponse> getGearRequirements(Long adventureId) {
        return gearRequirementRepository.findByAdventureId(adventureId)
                .stream()
                .map(adventureMapper::toResponse)
                .toList();
    }

    @Transactional
    public ReviewResponse addReview(Long adventureId, CreateReviewRequest request) {
        Adventure adventure = findAdventure(adventureId);

        AdventureReview review = AdventureReview.builder()
                .adventure(adventure)
                .rating(request.getRating())
                .comment(request.getComment().trim())
                .createdAt(Instant.now())
                .build();

        return adventureMapper.toResponse(reviewRepository.save(review));
    }

    @Transactional(readOnly = true)
    public AdventureRatingResponse getRatingSummary(Long adventureId) {
        findAdventure(adventureId);
        Double average = reviewRepository.getAverageRating(adventureId).orElse(0.0);
        Long totalReviews = reviewRepository.countByAdventureId(adventureId);
        return adventureMapper.toRatingResponse(adventureId, average, totalReviews);
    }

    @Transactional(readOnly = true)
    public GuideEligibilityResponse checkGuideEligibility(Long adventureId, Long guideId, LocalDate onDate) {
        Adventure adventure = findAdventure(adventureId);
        LocalDate effectiveDate = onDate != null ? onDate : LocalDate.now();

        validateEligibilityDate(effectiveDate);

        GuidesClientResult<RemoteGuideResponse> guideResult = guidesClientFacade.getGuide(guideId);
        GuidesClientResult<List<RemoteGuideLanguageResponse>> languagesResult = guidesClientFacade.getGuideLanguages(guideId);
        GuidesClientResult<List<RemoteCertificationResponse>> certificationsResult = guidesClientFacade.getActiveCertifications(guideId, effectiveDate);

        if (guideResult.isFallback() || languagesResult.isFallback() || certificationsResult.isFallback()) {
            return GuideEligibilityResponse.builder()
                    .adventureId(adventureId)
                    .guideId(guideId)
                    .guideName(guideResult.getPayload() != null ? guideResult.getPayload().getFullName() : "N/A")
                    .eligible(false)
                    .degradedMode(true)
                    .message(resolveFallbackMessage(guideResult, languagesResult, certificationsResult))
                    .languages(List.of())
                    .activeCertifications(0L)
                    .build();
        }

        RemoteGuideResponse guide = guideResult.getPayload();
        List<RemoteGuideLanguageResponse> languages = languagesResult.getPayload();
        List<RemoteCertificationResponse> certifications = certificationsResult.getPayload();

        validateGuidePresence(guide, guideId);
        validateGuideLanguageCoverage(languages);
        validateGuideRatingThreshold(guide.getRating(), adventure.getDifficulty());
        validateGuideCertificationCoverage(certifications, adventure.getDifficulty());

        return GuideEligibilityResponse.builder()
                .adventureId(adventureId)
                .guideId(guideId)
                .guideName(guide.getFullName())
                .eligible(true)
                .degradedMode(false)
                .message("Guide satisfies current eligibility rules.")
                .languages(languages.stream().map(RemoteGuideLanguageResponse::getLanguageName).distinct().toList())
                .activeCertifications((long) certifications.size())
                .build();
    }

    private Adventure findAdventure(Long id) {
        return adventureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Adventure with id " + id + " was not found."));
    }

    private AdventureCategory findCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category with id " + categoryId + " was not found."));
    }

    private void validateDateTimeRange(LocalDateTime fromDateTime, LocalDateTime toDateTime) {
        if (fromDateTime != null && toDateTime != null && !toDateTime.isAfter(fromDateTime)) {
            throw new BadRequestException("toDateTime must be after fromDateTime.");
        }
    }

    private void validateEligibilityDate(LocalDate date) {
        if (date.isBefore(LocalDate.now())) {
            throw new BadRequestException("Eligibility date cannot be in the past.");
        }
    }

    private void validateGuidePresence(RemoteGuideResponse guide, Long guideId) {
        if (guide == null || guide.getId() == null) {
            throw new ResourceNotFoundException("Guide with id " + guideId + " was not found in guides service.");
        }
    }

    private void validateGuideLanguageCoverage(List<RemoteGuideLanguageResponse> languages) {
        if (languages == null || languages.isEmpty()) {
            throw new BadRequestException("Guide must have at least one language configured.");
        }
    }

    private void validateGuideRatingThreshold(BigDecimal rating, AdventureDifficulty difficulty) {
        BigDecimal minRating = difficulty == AdventureDifficulty.HARD ? new BigDecimal("4.50") : new BigDecimal("3.50");
        if (rating == null || rating.compareTo(minRating) < 0) {
            throw new BadRequestException("Guide rating is below required threshold for selected adventure difficulty.");
        }
    }

    private void validateGuideCertificationCoverage(List<RemoteCertificationResponse> certifications,
                                                    AdventureDifficulty difficulty) {
        if (certifications == null || certifications.isEmpty()) {
            throw new BadRequestException("Guide must have at least one active certification.");
        }

        if (difficulty == AdventureDifficulty.HARD && certifications.size() < 2) {
            throw new BadRequestException("Hard adventures require at least two active guide certifications.");
        }
    }

    private String resolveFallbackMessage(GuidesClientResult<RemoteGuideResponse> guideResult,
                                          GuidesClientResult<List<RemoteGuideLanguageResponse>> languagesResult,
                                          GuidesClientResult<List<RemoteCertificationResponse>> certificationsResult) {
        if (guideResult.isFallback()) {
            return guideResult.getMessage();
        }
        if (languagesResult.isFallback()) {
            return languagesResult.getMessage();
        }
        return certificationsResult.getMessage();
    }
}

