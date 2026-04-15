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
@Schema(description = "Payload for creating adventure.")
public class CreateAdventureRequest {

    @NotBlank
    @Schema(example = "Kajak kroz kanjon")
    String title;

    @NotBlank
    @Schema(example = "Poludnevna tura kajakom kroz uski kanjon reke.")
    String description;

    @NotNull
    AdventureDifficulty difficulty;

    @NotNull
    @DecimalMin("0.0")
    @Schema(example = "45.00")
    BigDecimal basePrice;

    @NotNull
    Long categoryId;
}

