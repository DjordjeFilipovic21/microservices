package org.example.advanturesservice.dto.guide;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class GuideLanguageResponse {
    Long id;
    Long guideId;
    Long languageId;
    String languageName;
    Boolean primaryLanguage;
}

