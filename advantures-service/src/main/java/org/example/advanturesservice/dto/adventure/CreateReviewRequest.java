package org.example.advanturesservice.dto.adventure;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateReviewRequest {

    @NotNull
    @Min(1)
    @Max(5)
    Integer rating;

    @NotBlank
    String comment;
}

