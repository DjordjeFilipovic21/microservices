package org.example.advanturesservice.mapper;

import org.example.advanturesservice.dto.adventure.AdventureResponse;
import org.example.advanturesservice.dto.adventure.AdventureRatingResponse;
import org.example.advanturesservice.dto.adventure.CategoryResponse;
import org.example.advanturesservice.dto.adventure.GearRequirementResponse;
import org.example.advanturesservice.dto.adventure.ReviewResponse;
import org.example.advanturesservice.dto.adventure.TimeSlotResponse;
import org.example.advanturesservice.entity.Adventure;
import org.example.advanturesservice.entity.AdventureCategory;
import org.example.advanturesservice.entity.AdventureReview;
import org.example.advanturesservice.entity.GearRequirement;
import org.example.advanturesservice.entity.TimeSlot;
import org.springframework.stereotype.Component;

@Component
public class AdventureMapper {

    public AdventureResponse toResponse(Adventure adventure) {
        return AdventureResponse.builder()
                .id(adventure.getId())
                .title(adventure.getTitle())
                .description(adventure.getDescription())
                .difficulty(adventure.getDifficulty())
                .basePrice(adventure.getBasePrice())
                .categoryId(adventure.getCategory().getId())
                .categoryName(adventure.getCategory().getName())
                .build();
    }

    public CategoryResponse toResponse(AdventureCategory category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }

    public TimeSlotResponse toResponse(TimeSlot slot) {
        int available = slot.getMaxParticipants() - slot.getBookedParticipants();
        return TimeSlotResponse.builder()
                .id(slot.getId())
                .adventureId(slot.getAdventure().getId())
                .startTime(slot.getStartTime())
                .endTime(slot.getEndTime())
                .maxParticipants(slot.getMaxParticipants())
                .bookedParticipants(slot.getBookedParticipants())
                .availableSpots(Math.max(available, 0))
                .build();
    }

    public GearRequirementResponse toResponse(GearRequirement requirement) {
        return GearRequirementResponse.builder()
                .id(requirement.getId())
                .adventureId(requirement.getAdventure().getId())
                .itemName(requirement.getItemName())
                .mandatory(requirement.getMandatory())
                .build();
    }

    public ReviewResponse toResponse(AdventureReview review) {
        return ReviewResponse.builder()
                .id(review.getId())
                .adventureId(review.getAdventure().getId())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdAt(review.getCreatedAt())
                .build();
    }

    public AdventureRatingResponse toRatingResponse(Long adventureId, Double averageRating, Long totalReviews) {
        return AdventureRatingResponse.builder()
                .adventureId(adventureId)
                .averageRating(averageRating)
                .totalReviews(totalReviews)
                .build();
    }
}

