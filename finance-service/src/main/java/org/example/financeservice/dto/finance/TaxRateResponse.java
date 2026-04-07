package org.example.financeservice.dto.finance;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class TaxRateResponse {
    Long id;
    String taxName;
    BigDecimal percentage;
}
