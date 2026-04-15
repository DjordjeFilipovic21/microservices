package org.example.advanturesservice.dto.guide;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class CreateCertificationRequest {

    @NotBlank
    String certificationName;

    @NotNull
    @Future
    LocalDate expirationDate;
}

