package org.example.maintenanceservice.repository;

import org.example.maintenanceservice.entity.WorkOrder;
import org.example.maintenanceservice.entity.enums.WorkOrderStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {

    @Override
    @EntityGraph(attributePaths = {"worker", "task"})
    Optional<WorkOrder> findById(Long id);

    @Query("""
            select wo
            from WorkOrder wo
            join fetch wo.worker w
            join fetch wo.task t
            where (:status is null or wo.status = :status)
              and (:workerId is null or w.id = :workerId)
              and (:unitId is null or wo.unitId = :unitId)
            """)
    List<WorkOrder> search(@Param("status") WorkOrderStatus status,
                           @Param("workerId") Long workerId,
                           @Param("unitId") Long unitId);

    boolean existsByUnitIdAndTask_IdAndScheduledDateAndStatusIn(Long unitId,
                                                                Long taskId,
                                                                LocalDate scheduledDate,
                                                                List<WorkOrderStatus> statuses);

    @Query("""
            select new org.example.maintenanceservice.dto.maintenance.WorkerLoadSummaryResponse(
                w.id,
                concat(w.firstName, ' ', w.lastName),
                count(wo.id),
                coalesce(sum(t.estimatedDuration), 0)
            )
            from WorkOrder wo
            join wo.worker w
            join wo.task t
            where wo.status <> org.example.maintenanceservice.entity.enums.WorkOrderStatus.COMPLETED
            group by w.id, w.firstName, w.lastName
            order by count(wo.id) desc, w.lastName asc
            """)
    List<org.example.maintenanceservice.dto.maintenance.WorkerLoadSummaryResponse> summarizeWorkerLoad();
}
