package org.example.advanturesservice.mapper;

import org.example.advanturesservice.dto.guide.CertificationResponse;
import org.example.advanturesservice.dto.guide.GuideLanguageResponse;
import org.example.advanturesservice.dto.guide.GuideResponse;
import org.example.advanturesservice.dto.guide.LanguageResponse;
import org.example.advanturesservice.entity.Certification;
import org.example.advanturesservice.entity.GuideLanguage;
import org.example.advanturesservice.entity.GuideProfile;
import org.example.advanturesservice.entity.Language;
import org.springframework.stereotype.Component;

@Component
public class GuideMapper {

    public GuideResponse toResponse(GuideProfile guide) {
        return GuideResponse.builder()
                .id(guide.getId())
                .fullName(guide.getFullName())
                .biography(guide.getBiography())
                .rating(guide.getRating())
                .email(guide.getEmail())
                .phone(guide.getPhone())
                .build();
    }

    public LanguageResponse toResponse(Language language) {
        return LanguageResponse.builder()
                .id(language.getId())
                .name(language.getName())
                .build();
    }

    public GuideLanguageResponse toResponse(GuideLanguage guideLanguage) {
        return GuideLanguageResponse.builder()
                .id(guideLanguage.getId())
                .guideId(guideLanguage.getGuide().getId())
                .languageId(guideLanguage.getLanguage().getId())
                .languageName(guideLanguage.getLanguage().getName())
                .primaryLanguage(guideLanguage.getPrimaryLanguage())
                .build();
    }

    public CertificationResponse toResponse(Certification certification) {
        return CertificationResponse.builder()
                .id(certification.getId())
                .guideId(certification.getGuide().getId())
                .certificationName(certification.getCertificationName())
                .expirationDate(certification.getExpirationDate())
                .build();
    }
}

