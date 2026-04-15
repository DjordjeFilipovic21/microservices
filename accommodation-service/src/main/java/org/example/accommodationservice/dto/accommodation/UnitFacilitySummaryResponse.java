package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
@Schema(description = "Agregirani pregled sadržaja i doplata po smeštajnoj jedinici.")
public class UnitFacilitySummaryResponse {
    @Schema(description = "Identifikator jedinice.", example = "1")
    private Long unitId;

    @Schema(description = "Naziv jedinice.", example = "Eco Koliba Tara")
    private String unitName;

    @Schema(description = "Grad u kojem se jedinica nalazi.", example = "Tara")
    private String city;

    @Schema(description = "Broj povezanih sadržaja.", example = "2")
    private long facilityCount;

    @Schema(description = "Ukupna noćna doplata svih sadržaja.", example = "45.00")
    private BigDecimal totalFacilityIncrement;
}
