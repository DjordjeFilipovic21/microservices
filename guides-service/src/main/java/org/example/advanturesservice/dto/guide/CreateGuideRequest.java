package org.example.advanturesservice.dto.guide;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class CreateGuideRequest {

    @NotBlank
    String fullName;

    @NotBlank
    String biography;

    @NotNull
    @DecimalMin("1.00")
    @DecimalMax("5.00")
    BigDecimal rating;

    @NotBlank
    @Email
    String email;

    @NotBlank
    String phone;
}

