package org.example.bookingservice.dto.booking;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Schema(description = "Preview of the currently stored total price for a booking.")
@Value
@Builder
public class PricePreviewResponse {
    @Schema(description = "Booking identifier.", example = "1")
    Long bookingId;

    @Schema(description = "Current total booking price.", example = "475.00")
    BigDecimal totalPrice;
}
