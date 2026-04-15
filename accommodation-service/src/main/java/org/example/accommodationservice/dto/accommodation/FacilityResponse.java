package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
@Schema(description = "Prikaz sadržaja smeštajne jedinice.")
public class FacilityResponse {

    @Schema(description = "Identifikator sadržaja.", example = "1")
    Long id;

    @Schema(description = "Naziv sadržaja.", example = "Privatni bazen")
    String name;

    @Schema(description = "Fiksna doplata po noćenju.", example = "35.00")
    BigDecimal fixedPriceIncrement;
}
