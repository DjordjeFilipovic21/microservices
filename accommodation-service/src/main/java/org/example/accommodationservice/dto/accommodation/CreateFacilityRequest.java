package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(description = "Zahtev za kreiranje sadržaja.")
public class CreateFacilityRequest {

    @NotBlank
    @Size(max = 100)
    @Schema(description = "Naziv sadržaja.", example = "Privatni bazen")
    private String name;

    @NotNull
    @DecimalMin(value = "0.00")
    @Schema(description = "Fiksna doplata koju sadržaj dodaje po noćenju.", example = "35.00")
    private BigDecimal fixedPriceIncrement;
}
