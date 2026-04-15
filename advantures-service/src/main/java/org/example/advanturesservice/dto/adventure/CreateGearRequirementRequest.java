package org.example.advanturesservice.dto.adventure;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateGearRequirementRequest {

    @NotBlank
    String itemName;

    @NotNull
    Boolean mandatory;
}

