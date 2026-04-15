package org.example.maintenanceservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.maintenanceservice.dto.maintenance.CreateWorkerRequest;
import org.example.maintenanceservice.dto.maintenance.WorkerResponse;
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
@RequestMapping("/api/v1/workers")
@RequiredArgsConstructor
@Tag(name = "Workers", description = "Endpointi za zaposlene u sektoru održavanja.")
public class WorkerController {

    private final MaintenanceService maintenanceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create worker", description = "Dodaje novog zaposlenog i njegovu specijalnost.")
    public WorkerResponse createWorker(@Valid @RequestBody CreateWorkerRequest request) {
        return maintenanceService.createWorker(request);
    }

    @GetMapping
    @Operation(summary = "List workers", description = "Vraća sve zaposlene u održavanju.")
    public List<WorkerResponse> getWorkers() {
        return maintenanceService.getWorkers();
    }
}
