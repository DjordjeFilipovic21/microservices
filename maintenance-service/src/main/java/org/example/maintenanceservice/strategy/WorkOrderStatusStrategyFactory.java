package org.example.maintenanceservice.strategy;

import org.example.maintenanceservice.entity.enums.WorkOrderStatus;
import org.example.maintenanceservice.exception.BadRequestException;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class WorkOrderStatusStrategyFactory {

    private final Map<WorkOrderStatus, WorkOrderStatusStrategy> strategies;

    public WorkOrderStatusStrategyFactory(List<WorkOrderStatusStrategy> strategyList) {
        this.strategies = new EnumMap<>(WorkOrderStatus.class);
        for (WorkOrderStatusStrategy strategy : strategyList) {
            this.strategies.put(strategy.supportedStatus(), strategy);
        }
    }

    public WorkOrderStatusStrategy getStrategy(WorkOrderStatus status) {
        WorkOrderStatusStrategy strategy = strategies.get(status);
        if (strategy == null) {
            throw new BadRequestException("No strategy is defined for target status " + status + ".");
        }

        return strategy;
    }
}
