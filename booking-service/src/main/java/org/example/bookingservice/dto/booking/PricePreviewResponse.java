package org.example.bookingservice.dto.booking;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class PricePreviewResponse {
    Long bookingId;
    BigDecimal totalPrice;
}
