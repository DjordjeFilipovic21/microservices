package org.example.advanturesservice.client;

import org.example.advanturesservice.client.dto.RemoteCertificationResponse;
import org.example.advanturesservice.client.dto.RemoteGuideLanguageResponse;
import org.example.advanturesservice.client.dto.RemoteGuideResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@FeignClient(name = "guidesClient", url = "${guides-service.url}")
public interface GuidesClient {

    @GetMapping("/api/v1/guides/{id}")
    RemoteGuideResponse getGuide(@PathVariable("id") Long id);

    @GetMapping("/api/v1/guides/{guideId}/languages")
    List<RemoteGuideLanguageResponse> getGuideLanguages(@PathVariable("guideId") Long guideId);

    @GetMapping("/api/v1/guides/{guideId}/certifications/active")
    List<RemoteCertificationResponse> getActiveCertifications(
            @PathVariable("guideId") Long guideId,
            @RequestParam(value = "onDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate onDate
    );
}

