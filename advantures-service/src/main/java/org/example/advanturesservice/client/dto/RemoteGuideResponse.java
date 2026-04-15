package org.example.advanturesservice.client.dto;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class RemoteGuideResponse {
    Long id;
    String fullName;
    String biography;
    BigDecimal rating;
    String email;
    String phone;
}

