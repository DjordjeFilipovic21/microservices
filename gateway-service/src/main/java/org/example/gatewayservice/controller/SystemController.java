package org.example.gatewayservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.gatewayservice.dto.system.SystemStatusResponse;
import org.example.gatewayservice.service.SystemInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/system")
@Tag(name = "System", description = "Osnovne sistemske informacije Gateway mikroservisa.")
public class SystemController {

    private final SystemInfoService systemInfoService;

    public SystemController(SystemInfoService systemInfoService) {
        this.systemInfoService = systemInfoService;
    }

    @GetMapping("/status")
    @Operation(summary = "Status Gateway Service mikroservisa")
    public SystemStatusResponse getStatus() {
        return systemInfoService.getStatus();
    }
}
