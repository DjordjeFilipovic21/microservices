package org.example.maintenanceservice.service;

import lombok.RequiredArgsConstructor;
import org.example.maintenanceservice.dto.maintenance.CreateMaintenanceTaskRequest;
import org.example.maintenanceservice.dto.maintenance.CreateWorkOrderRequest;
import org.example.maintenanceservice.dto.maintenance.CreateWorkerRequest;
import org.example.maintenanceservice.dto.maintenance.MaintenanceLogResponse;
import org.example.maintenanceservice.dto.maintenance.MaintenanceTaskResponse;
import org.example.maintenanceservice.dto.maintenance.UpdateWorkOrderStatusRequest;
import org.example.maintenanceservice.dto.maintenance.WorkOrderResponse;
import org.example.maintenanceservice.dto.maintenance.WorkerLoadSummaryResponse;
import org.example.maintenanceservice.dto.maintenance.WorkerResponse;
import org.example.maintenanceservice.dto.integration.WorkOrderIntegrationContextResponse;
import org.example.maintenanceservice.dto.integration.WorkOrderPriceImpactResponse;
import org.example.maintenanceservice.entity.MaintenanceLog;
import org.example.maintenanceservice.entity.MaintenanceTask;
import org.example.maintenanceservice.entity.WorkOrder;
import org.example.maintenanceservice.entity.Worker;
import org.example.maintenanceservice.entity.enums.WorkOrderStatus;
import org.example.maintenanceservice.exception.BadRequestException;
import org.example.maintenanceservice.exception.ResourceNotFoundException;
import org.example.maintenanceservice.exception.ServiceUnavailableException;
import org.example.maintenanceservice.integration.AccommodationClientFacade;
import org.example.maintenanceservice.integration.AccommodationClientResult;
import org.example.maintenanceservice.integration.IntegrationResultStatus;
import org.example.maintenanceservice.mapper.MaintenanceMapper;
import org.example.maintenanceservice.repository.MaintenanceLogRepository;
import org.example.maintenanceservice.repository.MaintenanceTaskRepository;
import org.example.maintenanceservice.repository.WorkOrderRepository;
import org.example.maintenanceservice.repository.WorkerRepository;
import org.example.maintenanceservice.strategy.WorkOrderStatusStrategyFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceService {

    private final WorkerRepository workerRepository;
    private final MaintenanceTaskRepository maintenanceTaskRepository;
    private final WorkOrderRepository workOrderRepository;
    private final MaintenanceLogRepository maintenanceLogRepository;
    private final MaintenanceMapper maintenanceMapper;
    private final AccommodationClientFacade accommodationClientFacade;
    private final WorkOrderStatusStrategyFactory statusStrategyFactory;

    @Transactional
    public WorkerResponse createWorker(CreateWorkerRequest request) {
        Worker worker = Worker.builder()
                .firstName(request.getFirstName().trim())
                .lastName(request.getLastName().trim())
                .email(request.getEmail().trim())
                .specialty(request.getSpecialty())
                .build();

        return maintenanceMapper.toWorkerResponse(workerRepository.save(worker));
    }

    @Transactional(readOnly = true)
    public List<WorkerResponse> getWorkers() {
        return workerRepository.findAll()
                .stream()
                .map(maintenanceMapper::toWorkerResponse)
                .toList();
    }

    @Transactional
    public MaintenanceTaskResponse createTask(CreateMaintenanceTaskRequest request) {
        MaintenanceTask task = MaintenanceTask.builder()
                .name(request.getName().trim())
                .description(request.getDescription().trim())
                .estimatedDuration(request.getEstimatedDuration())
                .requiredSpecialty(request.getRequiredSpecialty())
                .build();

        return maintenanceMapper.toTaskResponse(maintenanceTaskRepository.save(task));
    }

    @Transactional(readOnly = true)
    public List<MaintenanceTaskResponse> getTasks() {
        return maintenanceTaskRepository.findAll()
                .stream()
                .map(maintenanceMapper::toTaskResponse)
                .toList();
    }

    @Transactional
    public WorkOrderResponse createWorkOrder(CreateWorkOrderRequest request) {
        Worker worker = getWorker(request.getWorkerId());
        MaintenanceTask task = getTask(request.getTaskId());
        validateWorkerSpecialty(worker, task);
        validateRemoteUnitForWorkOrder(request.getUnitId(), request.getScheduledDate());
        validateNoDuplicateActiveOrder(request.getUnitId(), task.getId(), request.getScheduledDate());

        WorkOrder workOrder = WorkOrder.builder()
                .unitId(request.getUnitId())
                .worker(worker)
                .task(task)
                .status(WorkOrderStatus.PENDING)
                .scheduledDate(request.getScheduledDate())
                .note(normalize(request.getNote()))
                .build();

        return maintenanceMapper.toWorkOrderResponse(workOrderRepository.save(workOrder));
    }

    @Transactional(readOnly = true)
    public WorkOrderResponse getWorkOrderById(Long id) {
        return maintenanceMapper.toWorkOrderResponse(getWorkOrder(id));
    }

    @Transactional(readOnly = true)
    public List<WorkOrderResponse> searchWorkOrders(WorkOrderStatus status, Long workerId, Long unitId) {
        return workOrderRepository.search(status, workerId, unitId)
                .stream()
                .map(maintenanceMapper::toWorkOrderResponse)
                .toList();
    }

    @Transactional
    public WorkOrderResponse updateWorkOrderStatus(Long id, UpdateWorkOrderStatusRequest request) {
        WorkOrder workOrder = getWorkOrder(id);
        validateStatusTransition(workOrder.getStatus(), request.getStatus());
        statusStrategyFactory.getStrategy(request.getStatus()).apply(workOrder, request.getNote());

        return maintenanceMapper.toWorkOrderResponse(workOrderRepository.save(workOrder));
    }

    @Transactional
    public void deleteWorkOrder(Long id) {
        WorkOrder workOrder = getWorkOrder(id);
        maintenanceLogRepository.deleteByWorkOrderId(id);
        workOrderRepository.delete(workOrder);
    }

    @Transactional(readOnly = true)
    public List<MaintenanceLogResponse> getLogsForUnit(Long unitId) {
        return maintenanceLogRepository.findByUnitIdOrderByLoggedAtDesc(unitId)
                .stream()
                .map(maintenanceMapper::toLogResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public WorkOrderIntegrationContextResponse getWorkOrderUnitContext(Long id) {
        WorkOrderResponse workOrder = getWorkOrderById(id);
        AccommodationClientResult<org.example.maintenanceservice.dto.integration.RemoteUnitResponse> result =
                accommodationClientFacade.getUnit(workOrder.getUnitId());

        return WorkOrderIntegrationContextResponse.builder()
                .workOrder(workOrder)
                .integrationStatus(result.getStatus())
                .integrationMessage(result.getMessage())
                .remoteUnit(result.getPayload())
                .build();
    }

    @Transactional(readOnly = true)
    public WorkOrderPriceImpactResponse getWorkOrderPriceImpact(Long id, LocalDate startDate, LocalDate endDate) {
        WorkOrderResponse workOrder = getWorkOrderById(id);
        AccommodationClientResult<org.example.maintenanceservice.dto.integration.RemoteUnitPricePreviewResponse> result =
                accommodationClientFacade.getPricePreview(workOrder.getUnitId(), startDate, endDate);

        return WorkOrderPriceImpactResponse.builder()
                .workOrder(workOrder)
                .integrationStatus(result.getStatus())
                .integrationMessage(result.getMessage())
                .unitPricePreview(result.getPayload())
                .build();
    }

    @Transactional(readOnly = true)
    public List<WorkerLoadSummaryResponse> getWorkerLoadSummary() {
        return workOrderRepository.summarizeWorkerLoad();
    }

    private void validateStatusTransition(WorkOrderStatus currentStatus, WorkOrderStatus newStatus) {
        if (currentStatus == newStatus) {
            throw new BadRequestException("Work order already has status " + newStatus + ".");
        }

        if (newStatus == WorkOrderStatus.COMPLETED && currentStatus != WorkOrderStatus.IN_PROGRESS) {
            throw new BadRequestException("Work order cannot be completed before it enters IN_PROGRESS status.");
        }

        if (currentStatus == WorkOrderStatus.COMPLETED) {
            throw new BadRequestException("Completed work order cannot change status.");
        }

        if (newStatus == WorkOrderStatus.PENDING) {
            throw new BadRequestException("Work order cannot transition back to PENDING once created.");
        }
    }

    private Worker getWorker(Long id) {
        return workerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Worker with id " + id + " was not found."));
    }

    private MaintenanceTask getTask(Long id) {
        return maintenanceTaskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task with id " + id + " was not found."));
    }

    private WorkOrder getWorkOrder(Long id) {
        return workOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Work order with id " + id + " was not found."));
    }

    private void validateWorkerSpecialty(Worker worker, MaintenanceTask task) {
        if (worker.getSpecialty() != task.getRequiredSpecialty()) {
            throw new BadRequestException("Worker specialty " + worker.getSpecialty()
                    + " does not match required specialty " + task.getRequiredSpecialty() + ".");
        }
    }

    private void validateRemoteUnitForWorkOrder(Long unitId, LocalDate scheduledDate) {
        AccommodationClientResult<org.example.maintenanceservice.dto.integration.RemoteUnitResponse> unitResult =
                accommodationClientFacade.getUnit(unitId);
        if (unitResult.getStatus() == IntegrationResultStatus.NOT_FOUND) {
            throw new ResourceNotFoundException("Unit with id " + unitId + " was not found in accommodation-service.");
        }
        if (unitResult.getStatus() == IntegrationResultStatus.SERVICE_UNAVAILABLE) {
            throw new ServiceUnavailableException(unitResult.getMessage());
        }
        if (!unitResult.isSuccess()) {
            throw new BadRequestException(unitResult.getMessage());
        }

        AccommodationClientResult<org.example.maintenanceservice.dto.integration.RemoteAvailabilityStatusResponse> availabilityResult =
                accommodationClientFacade.getAvailabilityStatus(unitId, scheduledDate);
        if (availabilityResult.getStatus() == IntegrationResultStatus.SERVICE_UNAVAILABLE) {
            throw new ServiceUnavailableException(availabilityResult.getMessage());
        }
        if (availabilityResult.getStatus() == IntegrationResultStatus.NOT_FOUND) {
            throw new ResourceNotFoundException("Unit with id " + unitId + " was not found in accommodation-service.");
        }
        if (!availabilityResult.isSuccess()) {
            throw new BadRequestException(availabilityResult.getMessage());
        }
        if (!availabilityResult.getPayload().isAvailable()) {
            throw new BadRequestException("Unit is blocked on scheduled date: " + availabilityResult.getPayload().getBlockingReason());
        }
    }

    private void validateNoDuplicateActiveOrder(Long unitId, Long taskId, LocalDate scheduledDate) {
        boolean exists = workOrderRepository.existsByUnitIdAndTask_IdAndScheduledDateAndStatusIn(
                unitId,
                taskId,
                scheduledDate,
                List.of(WorkOrderStatus.PENDING, WorkOrderStatus.IN_PROGRESS)
        );

        if (exists) {
            throw new BadRequestException("An active work order for the same unit, task and date already exists.");
        }
    }

    private String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
}
