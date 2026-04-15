package org.example.maintenanceservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.maintenanceservice.dto.maintenance.CreateMaintenanceTaskRequest;
import org.example.maintenanceservice.dto.maintenance.MaintenanceTaskResponse;
import org.example.maintenanceservice.service.MaintenanceService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
@Tag(name = "Maintenance tasks", description = "Endpointi za katalog poslova održavanja.")
public class MaintenanceTaskController {

    private final MaintenanceService maintenanceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create task", description = "Dodaje novi tip zadatka održavanja.")
    public MaintenanceTaskResponse createTask(@Valid @RequestBody CreateMaintenanceTaskRequest request) {
        return maintenanceService.createTask(request);
    }

    @GetMapping
    @Operation(summary = "List tasks", description = "Vraća sve tipove zadataka održavanja.")
    public List<MaintenanceTaskResponse> getTasks() {
        return maintenanceService.getTasks();
    }
}
