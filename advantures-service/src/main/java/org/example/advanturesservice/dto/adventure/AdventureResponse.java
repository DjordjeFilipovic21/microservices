package org.example.advanturesservice.dto.adventure;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;
import org.example.advanturesservice.entity.enums.AdventureDifficulty;

import java.math.BigDecimal;

@Value
@Builder
@Schema(description = "Adventure output payload.")
public class AdventureResponse {
    Long id;
    String title;
    String description;
    AdventureDifficulty difficulty;
    BigDecimal basePrice;
    Long categoryId;
    String categoryName;
}

