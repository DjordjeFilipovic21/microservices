package org.example.advanturesservice.dto.guide;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class AddGuideLanguageRequest {

    @NotNull
    Long languageId;

    @NotNull
    Boolean primaryLanguage;
}

