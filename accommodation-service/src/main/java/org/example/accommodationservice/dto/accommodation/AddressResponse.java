package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@Schema(description = "Prikaz adrese smeštajne jedinice.")
public class AddressResponse {

    @Schema(description = "Identifikator adrese.", example = "1")
    Long id;

    @Schema(description = "Grad.", example = "Zlatibor")
    String city;

    @Schema(description = "Poštanski broj.", example = "31315")
    String postalCode;

    @Schema(description = "Ulica i broj.", example = "Borova 12")
    String street;

    @Schema(description = "Država.", example = "Srbija")
    String country;
}
