package org.example.maintenanceservice.strategy;

import lombok.RequiredArgsConstructor;
import org.example.maintenanceservice.entity.MaintenanceLog;
import org.example.maintenanceservice.entity.WorkOrder;
import org.example.maintenanceservice.entity.enums.WorkOrderStatus;
import org.example.maintenanceservice.repository.MaintenanceLogRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class CompletedWorkOrderStatusStrategy implements WorkOrderStatusStrategy {

    private final MaintenanceLogRepository maintenanceLogRepository;

    @Override
    public WorkOrderStatus supportedStatus() {
        return WorkOrderStatus.COMPLETED;
    }

    @Override
    public void apply(WorkOrder workOrder, String note) {
        workOrder.setStatus(WorkOrderStatus.COMPLETED);
        workOrder.setCompletionDate(LocalDate.now());
        workOrder.setNote(normalize(note));

        MaintenanceLog log = MaintenanceLog.builder()
                .unitId(workOrder.getUnitId())
                .workOrder(workOrder)
                .description(normalize(note) != null ? normalize(note) : defaultCompletionDescription(workOrder))
                .loggedAt(Instant.now())
                .build();

        maintenanceLogRepository.save(log);
    }

    private String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }

    private String defaultCompletionDescription(WorkOrder workOrder) {
        return "Completed task '" + workOrder.getTask().getName() + "' for unit " + workOrder.getUnitId() + ".";
    }
}
