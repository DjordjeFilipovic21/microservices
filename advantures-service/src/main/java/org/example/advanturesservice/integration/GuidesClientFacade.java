package org.example.advanturesservice.integration;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.example.advanturesservice.client.GuidesClient;
import org.example.advanturesservice.client.dto.RemoteCertificationResponse;
import org.example.advanturesservice.client.dto.RemoteGuideLanguageResponse;
import org.example.advanturesservice.client.dto.RemoteGuideResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GuidesClientFacade {

    private final GuidesClient guidesClient;
    private final GuidesClientResultFactory resultFactory;

    @Retry(name = "guidesService", fallbackMethod = "getGuideFallback")
    @CircuitBreaker(name = "guidesService", fallbackMethod = "getGuideFallback")
    public GuidesClientResult<RemoteGuideResponse> getGuide(Long guideId) {
        return resultFactory.success(guidesClient.getGuide(guideId));
    }

    @Retry(name = "guidesService", fallbackMethod = "getGuideLanguagesFallback")
    @CircuitBreaker(name = "guidesService", fallbackMethod = "getGuideLanguagesFallback")
    public GuidesClientResult<List<RemoteGuideLanguageResponse>> getGuideLanguages(Long guideId) {
        return resultFactory.success(guidesClient.getGuideLanguages(guideId));
    }

    @Retry(name = "guidesService", fallbackMethod = "getActiveCertificationsFallback")
    @CircuitBreaker(name = "guidesService", fallbackMethod = "getActiveCertificationsFallback")
    public GuidesClientResult<List<RemoteCertificationResponse>> getActiveCertifications(Long guideId, LocalDate onDate) {
        return resultFactory.success(guidesClient.getActiveCertifications(guideId, onDate));
    }

    private GuidesClientResult<RemoteGuideResponse> getGuideFallback(Long guideId, Throwable throwable) {
        return resultFactory.fallback(null, buildFallbackMessage(throwable));
    }

    private GuidesClientResult<List<RemoteGuideLanguageResponse>> getGuideLanguagesFallback(Long guideId, Throwable throwable) {
        return resultFactory.fallback(List.of(), buildFallbackMessage(throwable));
    }

    private GuidesClientResult<List<RemoteCertificationResponse>> getActiveCertificationsFallback(Long guideId,
                                                                                                  LocalDate onDate,
                                                                                                  Throwable throwable) {
        return resultFactory.fallback(List.of(), buildFallbackMessage(throwable));
    }

    private String buildFallbackMessage(Throwable throwable) {
        String message = throwable.getMessage();
        if (message == null || message.isBlank()) {
            return "Guides service is temporarily unavailable.";
        }
        return "Guides service fallback activated: " + message;
    }
}

