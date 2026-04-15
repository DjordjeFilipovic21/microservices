package org.example.maintenanceservice.strategy;

import org.example.maintenanceservice.entity.WorkOrder;
import org.example.maintenanceservice.entity.enums.WorkOrderStatus;
import org.springframework.stereotype.Component;

@Component
public class InProgressWorkOrderStatusStrategy implements WorkOrderStatusStrategy {

    @Override
    public WorkOrderStatus supportedStatus() {
        return WorkOrderStatus.IN_PROGRESS;
    }

    @Override
    public void apply(WorkOrder workOrder, String note) {
        workOrder.setStatus(WorkOrderStatus.IN_PROGRESS);
        workOrder.setCompletionDate(null);
        workOrder.setNote(normalize(note));
    }

    private String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
}
