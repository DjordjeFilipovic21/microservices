package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;
import org.example.accommodationservice.entity.enums.UnitType;

import java.math.BigDecimal;
import java.util.List;

@Value
@Builder
@Schema(description = "Detaljan prikaz smeštajne jedinice.")
public class UnitResponse {

    @Schema(description = "Identifikator jedinice.", example = "1")
    Long id;

    @Schema(description = "Naziv jedinice.", example = "Eco Koliba Tara")
    String name;

    @Schema(description = "Tip jedinice.", example = "CABIN")
    UnitType type;

    @Schema(description = "Osnovna cena po noćenju.", example = "80.00")
    BigDecimal basePricePerNight;

    @Schema(description = "Adresa jedinice.")
    AddressResponse address;

    @Schema(description = "Sadržaji povezani sa jedinicom.")
    List<FacilityResponse> facilities;
}
