package org.example.advanturesservice.dto.adventure;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class CreateTimeSlotRequest {

    @NotNull
    @Future
    LocalDateTime startTime;

    @NotNull
    @Future
    LocalDateTime endTime;

    @NotNull
    @Min(1)
    Integer maxParticipants;
}

