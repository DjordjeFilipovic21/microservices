package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
@Schema(description = "Prikaz izračunate cene smeštaja za zadati interval.")
public class UnitPricePreviewResponse {

    @Schema(description = "Identifikator jedinice.", example = "1")
    Long unitId;

    @Schema(description = "Broj noćenja.", example = "4")
    long nights;

    @Schema(description = "Ukupna osnovna cena bez sadržaja.", example = "360.00")
    BigDecimal baseAmount;

    @Schema(description = "Ukupna doplata za sadržaje.", example = "180.00")
    BigDecimal facilitySurcharge;

    @Schema(description = "Konačna izračunata cena.", example = "540.00")
    BigDecimal totalAmount;
}
