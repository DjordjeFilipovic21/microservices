package org.example.advanturesservice.dto.guide;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class GuideResponse {
    Long id;
    String fullName;
    String biography;
    BigDecimal rating;
    String email;
    String phone;
}

