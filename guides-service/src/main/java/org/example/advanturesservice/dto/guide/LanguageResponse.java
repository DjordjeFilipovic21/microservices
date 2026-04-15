package org.example.advanturesservice.dto.guide;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class LanguageResponse {
    Long id;
    String name;
}

