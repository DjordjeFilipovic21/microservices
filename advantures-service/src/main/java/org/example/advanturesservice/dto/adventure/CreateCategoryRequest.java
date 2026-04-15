package org.example.advanturesservice.dto.adventure;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateCategoryRequest {
    @NotBlank
    String name;

    @NotBlank
    String description;
}

