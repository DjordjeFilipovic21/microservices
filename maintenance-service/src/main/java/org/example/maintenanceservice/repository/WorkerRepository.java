package org.example.maintenanceservice.repository;

import org.example.maintenanceservice.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerRepository extends JpaRepository<Worker, Long> {
}
