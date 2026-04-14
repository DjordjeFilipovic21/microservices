package org.example.maintenanceservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.maintenanceservice.dto.maintenance.CreateWorkOrderRequest;
import org.example.maintenanceservice.dto.maintenance.UpdateWorkOrderStatusRequest;
import org.example.maintenanceservice.dto.maintenance.WorkOrderResponse;
import org.example.maintenanceservice.dto.maintenance.WorkerLoadSummaryResponse;
import org.example.maintenanceservice.dto.integration.WorkOrderIntegrationContextResponse;
import org.example.maintenanceservice.dto.integration.WorkOrderPriceImpactResponse;
import org.example.maintenanceservice.entity.enums.WorkOrderStatus;
import org.example.maintenanceservice.service.MaintenanceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/work-orders")
@RequiredArgsConstructor
@Tag(name = "Work orders", description = "Endpointi za radne naloge održavanja.")
public class WorkOrderController {

    private final MaintenanceService maintenanceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create work order", description = "Kreira novi radni nalog za smeštajnu jedinicu.")
    public WorkOrderResponse createWorkOrder(@Valid @RequestBody CreateWorkOrderRequest request) {
        return maintenanceService.createWorkOrder(request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get work order by id", description = "Vraća detalje jednog radnog naloga.")
    public WorkOrderResponse getWorkOrderById(@PathVariable Long id) {
        return maintenanceService.getWorkOrderById(id);
    }

    @GetMapping("/search")
    @Operation(summary = "Search work orders", description = "Filtrira radne naloge po statusu, radniku i jedinici.")
    public List<WorkOrderResponse> searchWorkOrders(@RequestParam(required = false) WorkOrderStatus status,
                                                    @RequestParam(required = false) Long workerId,
                                                    @RequestParam(required = false) Long unitId) {
        return maintenanceService.searchWorkOrders(status, workerId, unitId);
    }

    @GetMapping("/worker-load")
    @Operation(summary = "Get worker load summary", description = "Agregira aktivne radne naloge i procenjeno vreme po radniku.")
    public List<WorkerLoadSummaryResponse> getWorkerLoadSummary() {
        return maintenanceService.getWorkerLoadSummary();
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update work order status", description = "Menja status naloga i kod završetka automatski pravi maintenance log.")
    public WorkOrderResponse updateWorkOrderStatus(@PathVariable Long id,
                                                   @Valid @RequestBody UpdateWorkOrderStatusRequest request) {
        return maintenanceService.updateWorkOrderStatus(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete work order", description = "Briše radni nalog iz sistema.")
    public void deleteWorkOrder(@PathVariable Long id) {
        maintenanceService.deleteWorkOrder(id);
    }

    @GetMapping("/{id}/unit-context")
    @Operation(summary = "Get work order unit context", description = "Vraća lokalni radni nalog zajedno sa daljinskim podacima o smeštajnoj jedinici.")
    public WorkOrderIntegrationContextResponse getWorkOrderUnitContext(@PathVariable Long id) {
        return maintenanceService.getWorkOrderUnitContext(id);
    }

    @GetMapping("/{id}/unit-price-preview")
    @Operation(summary = "Get work order unit price preview", description = "Poziva accommodation-service i vraća remote price preview za jedinicu vezanu za nalog.")
    public WorkOrderPriceImpactResponse getWorkOrderPriceImpact(@PathVariable Long id,
                                                                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return maintenanceService.getWorkOrderPriceImpact(id, startDate, endDate);
    }
}
