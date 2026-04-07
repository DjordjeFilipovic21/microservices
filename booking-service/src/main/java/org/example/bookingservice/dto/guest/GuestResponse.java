package org.example.bookingservice.dto.guest;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class GuestResponse {
    Long id;
    String firstName;
    String lastName;
    String email;
}
