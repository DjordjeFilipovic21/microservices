package org.example.financeservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.financeservice.dto.system.SystemStatusResponse;
import org.example.financeservice.service.SystemInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/system")
@RequiredArgsConstructor
public class SystemController {

    private final SystemInfoService systemInfoService;

    @GetMapping("/status")
    public SystemStatusResponse status() {
        return systemInfoService.getStatus();
    }
}
