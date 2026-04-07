package org.example.bookingservice.dto.booking;

import lombok.Builder;
import lombok.Value;
import org.example.bookingservice.entity.enums.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

@Value
@Builder
public class BookingResponse {
    Long id;
    Long guestId;
    Long unitId;
    Long policyId;
    LocalDate startDate;
    LocalDate endDate;
    BigDecimal totalPrice;
    BookingStatus status;
}
