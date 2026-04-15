package org.example.maintenanceservice.mapper;

import org.example.maintenanceservice.dto.maintenance.MaintenanceLogResponse;
import org.example.maintenanceservice.dto.maintenance.MaintenanceTaskResponse;
import org.example.maintenanceservice.dto.maintenance.WorkOrderResponse;
import org.example.maintenanceservice.dto.maintenance.WorkerResponse;
import org.example.maintenanceservice.entity.MaintenanceLog;
import org.example.maintenanceservice.entity.MaintenanceTask;
import org.example.maintenanceservice.entity.WorkOrder;
import org.example.maintenanceservice.entity.Worker;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceMapper {

    public WorkerResponse toWorkerResponse(Worker worker) {
        return WorkerResponse.builder()
                .id(worker.getId())
                .firstName(worker.getFirstName())
                .lastName(worker.getLastName())
                .email(worker.getEmail())
                .specialty(worker.getSpecialty())
                .build();
    }

    public MaintenanceTaskResponse toTaskResponse(MaintenanceTask task) {
        return MaintenanceTaskResponse.builder()
                .id(task.getId())
                .name(task.getName())
                .description(task.getDescription())
                .estimatedDuration(task.getEstimatedDuration())
                .requiredSpecialty(task.getRequiredSpecialty())
                .build();
    }

    public WorkOrderResponse toWorkOrderResponse(WorkOrder workOrder) {
        return WorkOrderResponse.builder()
                .id(workOrder.getId())
                .unitId(workOrder.getUnitId())
                .worker(toWorkerResponse(workOrder.getWorker()))
                .task(toTaskResponse(workOrder.getTask()))
                .status(workOrder.getStatus())
                .scheduledDate(workOrder.getScheduledDate())
                .completionDate(workOrder.getCompletionDate())
                .note(workOrder.getNote())
                .build();
    }

    public MaintenanceLogResponse toLogResponse(MaintenanceLog log) {
        return MaintenanceLogResponse.builder()
                .id(log.getId())
                .unitId(log.getUnitId())
                .workOrderId(log.getWorkOrder().getId())
                .description(log.getDescription())
                .loggedAt(log.getLoggedAt())
                .build();
    }
}
