package org.example.financeservice.dto.finance;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class PaymentMethodResponse {
    Long id;
    String methodName;
    boolean isActive;
}
