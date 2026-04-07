package org.example.financeservice.dto.finance;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class CreateTaxRateRequest {
    @NotBlank
    String taxName;

    @NotNull
    @DecimalMin("0.0")
    BigDecimal percentage;
}
