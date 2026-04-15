package org.example.advanturesservice.repository;

import org.example.advanturesservice.entity.GuideLanguage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GuideLanguageRepository extends JpaRepository<GuideLanguage, Long> {

    Optional<GuideLanguage> findByGuideIdAndLanguageId(Long guideId, Long languageId);

    List<GuideLanguage> findByGuideId(Long guideId);
}

