package org.example.advanturesservice.dto.adventure;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class AdventureRatingResponse {
    Long adventureId;
    Double averageRating;
    Long totalReviews;
}

