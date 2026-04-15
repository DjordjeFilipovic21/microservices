package org.example.accommodationservice.dto.accommodation;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Lokacija smeštajne jedinice.")
public class AddressRequest {

    @NotBlank
    @Size(max = 80)
    @Schema(description = "Grad u kojem se jedinica nalazi.", example = "Zlatibor")
    private String city;

    @NotBlank
    @Size(max = 20)
    @Schema(description = "Poštanski broj.", example = "31315")
    private String postalCode;

    @NotBlank
    @Size(max = 120)
    @Schema(description = "Ulica i broj.", example = "Borova 12")
    private String street;

    @NotBlank
    @Size(max = 80)
    @Schema(description = "Država.", example = "Srbija")
    private String country;
}
