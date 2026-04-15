package org.example.advanturesservice.dto.guide;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class CertificationResponse {
    Long id;
    Long guideId;
    String certificationName;
    LocalDate expirationDate;
}

