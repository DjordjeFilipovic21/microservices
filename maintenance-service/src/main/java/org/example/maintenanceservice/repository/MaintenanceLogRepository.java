package org.example.maintenanceservice.repository;

import org.example.maintenanceservice.entity.MaintenanceLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaintenanceLogRepository extends JpaRepository<MaintenanceLog, Long> {

    List<MaintenanceLog> findByUnitIdOrderByLoggedAtDesc(Long unitId);

    void deleteByWorkOrderId(Long workOrderId);
}
