package org.example.advanturesservice.service;

import lombok.RequiredArgsConstructor;
import org.example.advanturesservice.dto.adventure.AdventureRatingResponse;
import org.example.advanturesservice.dto.adventure.AdventureResponse;
import org.example.advanturesservice.dto.adventure.CategoryResponse;
import org.example.advanturesservice.dto.adventure.CreateAdventureRequest;
import org.example.advanturesservice.dto.adventure.CreateCategoryRequest;
import org.example.advanturesservice.dto.adventure.CreateGearRequirementRequest;
import org.example.advanturesservice.dto.adventure.CreateReviewRequest;
import org.example.advanturesservice.dto.adventure.CreateTimeSlotRequest;
import org.example.advanturesservice.dto.adventure.GearRequirementResponse;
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
import org.example.advanturesservice.repository.AdventureCategoryRepository;
import org.example.advanturesservice.repository.AdventureRepository;
import org.example.advanturesservice.repository.AdventureReviewRepository;
import org.example.advanturesservice.repository.GearRequirementRepository;
import org.example.advanturesservice.repository.TimeSlotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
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

    private Adventure findAdventure(Long id) {
        return adventureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Adventure with id " + id + " was not found."));
    }

    private AdventureCategory findCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category with id " + categoryId + " was not found."));
    }
}

