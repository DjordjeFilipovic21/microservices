package org.example.accommodationservice.dto.integration;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class RemoteUnitBookingSummaryResponse {
    Long unitId;
    long activeBookingCount;
    boolean hasActiveBookings;
}
