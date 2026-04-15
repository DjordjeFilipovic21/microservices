package org.example.advanturesservice.dto.adventure;

import lombok.Builder;
import lombok.Value;

import java.util.List;

@Value
@Builder
public class GuideEligibilityResponse {
    Long adventureId;
    Long guideId;
    String guideName;
    Boolean eligible;
    Boolean degradedMode;
    String message;
    List<String> languages;
    Long activeCertifications;
}

