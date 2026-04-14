package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
@Schema(description = "Prikaz dostupnosti jedinice za konkretan datum.")
public class UnitAvailabilityStatusResponse {

    @Schema(description = "Identifikator jedinice.", example = "1")
    Long unitId;

    @Schema(description = "Naziv jedinice.", example = "Eco Koliba Tara")
    String unitName;

    @Schema(description = "Datum za koji je izvršena provera.", example = "2026-07-10")
    LocalDate checkedDate;

    @Schema(description = "Da li je jedinica slobodna tog datuma.", example = "false")
    boolean available;

    @Schema(description = "Razlog blokade ako jedinica nije dostupna.", example = "Redovno odrzavanje")
    String blockingReason;
}
