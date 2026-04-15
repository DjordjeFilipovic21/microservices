package org.example.advanturesservice.client.dto;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class RemoteCertificationResponse {
    Long id;
    Long guideId;
    String certificationName;
    LocalDate expirationDate;
}

