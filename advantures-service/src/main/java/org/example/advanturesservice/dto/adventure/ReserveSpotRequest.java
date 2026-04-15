package org.example.advanturesservice.dto.adventure;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ReserveSpotRequest {

    @NotNull
    @Min(1)
    Integer participants;
}

