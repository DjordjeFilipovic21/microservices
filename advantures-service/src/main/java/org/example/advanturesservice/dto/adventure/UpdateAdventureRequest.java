package org.example.advanturesservice.dto.adventure;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;
import org.example.advanturesservice.entity.enums.AdventureDifficulty;

import java.math.BigDecimal;

@Value
@Builder
@Schema(description = "Payload for updating adventure.")
public class UpdateAdventureRequest {

    @NotBlank
    String title;

    @NotBlank
    String description;

    @NotNull
    AdventureDifficulty difficulty;

    @NotNull
    @DecimalMin("0.0")
    BigDecimal basePrice;

    @NotNull
    Long categoryId;
}

