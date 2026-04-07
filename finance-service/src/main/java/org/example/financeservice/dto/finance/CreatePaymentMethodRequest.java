package org.example.financeservice.dto.finance;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreatePaymentMethodRequest {
    @NotBlank
    String methodName;

    boolean isActive;
}
