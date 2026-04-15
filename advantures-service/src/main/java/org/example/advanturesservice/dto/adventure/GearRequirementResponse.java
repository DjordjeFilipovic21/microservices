package org.example.advanturesservice.dto.adventure;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class GearRequirementResponse {
    Long id;
    Long adventureId;
    String itemName;
    Boolean mandatory;
}

