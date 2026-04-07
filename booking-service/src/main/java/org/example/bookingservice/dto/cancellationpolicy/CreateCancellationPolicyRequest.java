package org.example.bookingservice.dto.cancellationpolicy;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class CreateCancellationPolicyRequest {
    @NotBlank
    String policyName;

    @NotNull
    @DecimalMin("0.0")
    BigDecimal refundPercentage;
}
