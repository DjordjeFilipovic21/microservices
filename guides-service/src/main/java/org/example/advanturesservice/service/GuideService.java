package org.example.advanturesservice.service;

import lombok.RequiredArgsConstructor;
import org.example.advanturesservice.dto.guide.AddGuideLanguageRequest;
import org.example.advanturesservice.dto.guide.CertificationResponse;
import org.example.advanturesservice.dto.guide.CreateCertificationRequest;
import org.example.advanturesservice.dto.guide.CreateGuideRequest;
import org.example.advanturesservice.dto.guide.CreateLanguageRequest;
import org.example.advanturesservice.dto.guide.GuideLanguageResponse;
import org.example.advanturesservice.dto.guide.GuideResponse;
import org.example.advanturesservice.dto.guide.LanguageResponse;
import org.example.advanturesservice.dto.guide.UpdateGuideRequest;
import org.example.advanturesservice.entity.Certification;
import org.example.advanturesservice.entity.GuideLanguage;
import org.example.advanturesservice.entity.GuideProfile;
import org.example.advanturesservice.entity.Language;
import org.example.advanturesservice.exception.BadRequestException;
import org.example.advanturesservice.exception.ResourceNotFoundException;
import org.example.advanturesservice.mapper.GuideMapper;
import org.example.advanturesservice.repository.CertificationRepository;
import org.example.advanturesservice.repository.GuideLanguageRepository;
import org.example.advanturesservice.repository.GuideProfileRepository;
import org.example.advanturesservice.repository.LanguageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GuideService {

    private final GuideProfileRepository guideRepository;
    private final LanguageRepository languageRepository;
    private final GuideLanguageRepository guideLanguageRepository;
    private final CertificationRepository certificationRepository;
    private final GuideMapper guideMapper;

    @Transactional
    public GuideResponse createGuide(CreateGuideRequest request) {
        String email = request.getEmail().trim();
        guideRepository.findByEmailIgnoreCase(email)
                .ifPresent(existing -> {
                    throw new BadRequestException("Guide with email '" + email + "' already exists.");
                });

        GuideProfile guide = GuideProfile.builder()
                .fullName(request.getFullName().trim())
                .biography(request.getBiography().trim())
                .rating(request.getRating())
                .email(email)
                .phone(request.getPhone().trim())
                .build();

        return guideMapper.toResponse(guideRepository.save(guide));
    }

    @Transactional(readOnly = true)
    public GuideResponse getGuide(Long id) {
        return guideMapper.toResponse(findGuide(id));
    }

    @Transactional(readOnly = true)
    public List<GuideResponse> searchGuides(String language, BigDecimal minRating) {
        return guideRepository.search(language, minRating)
                .stream()
                .map(guideMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<GuideResponse> searchCertifiedGuides(String language, BigDecimal minRating, LocalDate onDate) {
        if (language == null || language.isBlank()) {
            throw new BadRequestException("Language is required for certified guide search.");
        }
        BigDecimal effectiveMinRating = minRating != null ? minRating : BigDecimal.ONE;
        LocalDate effectiveDate = onDate != null ? onDate : LocalDate.now();

        return guideRepository.findCertifiedGuidesByLanguageAndRating(language.trim(), effectiveMinRating, effectiveDate)
                .stream()
                .map(guideMapper::toResponse)
                .toList();
    }

    @Transactional
    public GuideResponse updateGuide(Long id, UpdateGuideRequest request) {
        GuideProfile guide = findGuide(id);
        guide.setFullName(request.getFullName().trim());
        guide.setBiography(request.getBiography().trim());
        guide.setRating(request.getRating());
        guide.setPhone(request.getPhone().trim());
        return guideMapper.toResponse(guide);
    }

    @Transactional
    public void deleteGuide(Long id) {
        GuideProfile guide = findGuide(id);
        guideRepository.delete(guide);
    }

    @Transactional
    public LanguageResponse createLanguage(CreateLanguageRequest request) {
        String languageName = request.getName().trim();
        languageRepository.findByNameIgnoreCase(languageName)
                .ifPresent(existing -> {
                    throw new BadRequestException("Language with name '" + languageName + "' already exists.");
                });

        Language language = Language.builder().name(languageName).build();
        return guideMapper.toResponse(languageRepository.save(language));
    }

    @Transactional(readOnly = true)
    public List<LanguageResponse> getLanguages() {
        return languageRepository.findAll().stream().map(guideMapper::toResponse).toList();
    }

    @Transactional
    public GuideLanguageResponse addLanguageToGuide(Long guideId, AddGuideLanguageRequest request) {
        GuideProfile guide = findGuide(guideId);
        Language language = findLanguage(request.getLanguageId());

        guideLanguageRepository.findByGuideIdAndLanguageId(guideId, request.getLanguageId())
                .ifPresent(existing -> {
                    throw new BadRequestException("Guide already has this language assigned.");
                });

        GuideLanguage guideLanguage = GuideLanguage.builder()
                .guide(guide)
                .language(language)
                .primaryLanguage(request.getPrimaryLanguage())
                .build();

        return guideMapper.toResponse(guideLanguageRepository.save(guideLanguage));
    }

    @Transactional(readOnly = true)
    public List<GuideLanguageResponse> getGuideLanguages(Long guideId) {
        findGuide(guideId);
        return guideLanguageRepository.findByGuideId(guideId).stream().map(guideMapper::toResponse).toList();
    }

    @Transactional
    public CertificationResponse addCertification(Long guideId, CreateCertificationRequest request) {
        GuideProfile guide = findGuide(guideId);

        if (!request.getExpirationDate().isAfter(LocalDate.now())) {
            throw new BadRequestException("Certification expiration date must be in the future.");
        }

        Certification certification = Certification.builder()
                .guide(guide)
                .certificationName(request.getCertificationName().trim())
                .expirationDate(request.getExpirationDate())
                .build();

        return guideMapper.toResponse(certificationRepository.save(certification));
    }

    @Transactional(readOnly = true)
    public List<CertificationResponse> getActiveCertifications(Long guideId, LocalDate onDate) {
        findGuide(guideId);
        LocalDate date = onDate != null ? onDate : LocalDate.now();
        return certificationRepository.findByGuideIdAndExpirationDateGreaterThanEqual(guideId, date)
                .stream()
                .map(guideMapper::toResponse)
                .toList();
    }

    private GuideProfile findGuide(Long id) {
        return guideRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Guide with id " + id + " was not found."));
    }

    private Language findLanguage(Long id) {
        return languageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Language with id " + id + " was not found."));
    }
}

