package org.example.maintenanceservice.strategy;

import org.example.maintenanceservice.entity.WorkOrder;
import org.example.maintenanceservice.entity.enums.WorkOrderStatus;

public interface WorkOrderStatusStrategy {

    WorkOrderStatus supportedStatus();

    void apply(WorkOrder workOrder, String note);
}
