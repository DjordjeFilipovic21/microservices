package org.example.bookingservice.dto.booking;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;
import org.example.bookingservice.entity.enums.BookingStatus;

@Value
@Builder
public class UpdateBookingStatusRequest {
    @NotNull
    BookingStatus status;

    String note;
}
