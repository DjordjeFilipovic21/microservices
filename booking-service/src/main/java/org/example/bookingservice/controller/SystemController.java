package org.example.bookingservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.bookingservice.dto.system.SystemStatusResponse;
import org.example.bookingservice.service.SystemInfoService;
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
