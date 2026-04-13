package org.example.authservice.service;

import org.example.authservice.dto.system.SystemStatusResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class SystemInfoService {

    public SystemStatusResponse getStatus() {
        return SystemStatusResponse.builder()
                .serviceName("auth-service")
                .version("v3-zadatak3")
                .timestamp(Instant.now())
                .status("UP")
                .build();
    }
}
