package org.example.advanturesservice.dto.guide;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateLanguageRequest {

    @NotBlank
    String name;
}

