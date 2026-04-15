package org.example.advanturesservice.client.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class RemoteGuideLanguageResponse {
    Long id;
    Long guideId;
    Long languageId;
    String languageName;
    Boolean primaryLanguage;
}

