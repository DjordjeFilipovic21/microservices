package org.example.gatewayservice.service;

import org.example.gatewayservice.dto.system.SystemStatusResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class SystemInfoService {

    public SystemStatusResponse getStatus() {
        return new SystemStatusResponse(
                "gateway-service",
                "v3-zadatak3",
                Instant.now(),
                "UP"
        );
    }
}
