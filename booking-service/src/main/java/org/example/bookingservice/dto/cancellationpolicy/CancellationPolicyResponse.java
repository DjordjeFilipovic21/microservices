package org.example.bookingservice.dto.cancellationpolicy;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class CancellationPolicyResponse {
    Long id;
    String policyName;
    BigDecimal refundPercentage;
}
