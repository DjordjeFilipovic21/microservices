package org.example.financeservice.dto.finance;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class RegisterTransactionRequest {
    @NotNull
    Long paymentMethodId;

    @NotNull
    @DecimalMin("0.0")
    BigDecimal amount;
}
