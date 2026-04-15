package org.example.advanturesservice.dto.adventure;

import lombok.Builder;
import lombok.Value;

import java.time.Instant;

@Value
@Builder
public class ReviewResponse {
    Long id;
    Long adventureId;
    Integer rating;
    String comment;
    Instant createdAt;
}

