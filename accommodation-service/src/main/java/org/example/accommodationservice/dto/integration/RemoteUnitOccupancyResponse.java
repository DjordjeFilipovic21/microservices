package org.example.accommodationservice.dto.integration;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class RemoteUnitOccupancyResponse {
    Long unitId;
    LocalDate date;
    boolean occupied;
    Long bookingId;
    String bookingStatus;
}
