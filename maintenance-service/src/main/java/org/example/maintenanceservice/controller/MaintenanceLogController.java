package org.example.maintenanceservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.maintenanceservice.dto.maintenance.MaintenanceLogResponse;
import org.example.maintenanceservice.service.MaintenanceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/units/{unitId}/maintenance-logs")
@RequiredArgsConstructor
@Tag(name = "Maintenance logs", description = "Endpointi za istoriju završenih intervencija.")
public class MaintenanceLogController {

    private final MaintenanceService maintenanceService;

    @GetMapping
    @Operation(summary = "List logs by unit", description = "Vraća istoriju održavanja za određenu smeštajnu jedinicu.")
    public List<MaintenanceLogResponse> getLogsForUnit(@PathVariable Long unitId) {
        return maintenanceService.getLogsForUnit(unitId);
    }
}
