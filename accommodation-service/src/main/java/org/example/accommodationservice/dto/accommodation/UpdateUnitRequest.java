package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.example.accommodationservice.entity.enums.UnitType;

import java.math.BigDecimal;
import java.util.Set;

@Getter
@Setter
@Schema(description = "Zahtev za izmenu smeštajne jedinice.")
public class UpdateUnitRequest {

    @NotBlank
    @Size(max = 120)
    @Schema(description = "Naziv jedinice.", example = "Eco Koliba Tara Premium")
    private String name;

    @NotNull
    @Schema(description = "Tip jedinice.", example = "CABIN")
    private UnitType type;

    @NotNull
    @DecimalMin(value = "0.01")
    @Schema(description = "Nova osnovna cena po noćenju.", example = "95.00")
    private BigDecimal basePricePerNight;

    @Valid
    @NotNull
    @Schema(description = "Nova adresa jedinice.")
    private AddressRequest address;

    @NotEmpty
    @ArraySchema(schema = @Schema(description = "Lista identifikatora sadržaja.", example = "1"))
    private Set<Long> facilityIds;
}
