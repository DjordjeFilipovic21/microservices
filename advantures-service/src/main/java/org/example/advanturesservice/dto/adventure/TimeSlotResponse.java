package org.example.advanturesservice.dto.adventure;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class TimeSlotResponse {
    Long id;
    Long adventureId;
    LocalDateTime startTime;
    LocalDateTime endTime;
    Integer maxParticipants;
    Integer bookedParticipants;
    Integer availableSpots;
}

