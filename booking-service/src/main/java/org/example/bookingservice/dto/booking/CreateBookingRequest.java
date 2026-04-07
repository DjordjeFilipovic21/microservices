package org.example.bookingservice.dto.booking;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;

@Value
@Builder
public class CreateBookingRequest {
    @NotNull
    Long guestId;

    @NotNull
    Long unitId;

    Long policyId;

    @NotNull
    @Future
    LocalDate startDate;

    @NotNull
    @Future
    LocalDate endDate;

    @NotNull
    @DecimalMin("0.0")
    BigDecimal totalPrice;
}
