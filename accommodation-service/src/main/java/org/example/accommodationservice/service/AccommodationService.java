package org.example.accommodationservice.service;

import lombok.RequiredArgsConstructor;
import org.example.accommodationservice.dto.accommodation.AddressRequest;
import org.example.accommodationservice.dto.accommodation.AvailabilityBlockResponse;
import org.example.accommodationservice.dto.accommodation.CreateAvailabilityBlockRequest;
import org.example.accommodationservice.dto.accommodation.CreateFacilityRequest;
import org.example.accommodationservice.dto.accommodation.CreatePriceTierRequest;
import org.example.accommodationservice.dto.accommodation.CreateUnitRequest;
import org.example.accommodationservice.dto.accommodation.FacilityResponse;
import org.example.accommodationservice.dto.accommodation.PriceTierResponse;
import org.example.accommodationservice.dto.accommodation.UnitPricePreviewResponse;
import org.example.accommodationservice.dto.accommodation.UnitResponse;
import org.example.accommodationservice.dto.accommodation.UnitAvailabilityStatusResponse;
import org.example.accommodationservice.dto.accommodation.UnitFacilitySummaryResponse;
import org.example.accommodationservice.dto.accommodation.UpdateUnitRequest;
import org.example.accommodationservice.entity.Address;
import org.example.accommodationservice.entity.AvailabilityCalendar;
import org.example.accommodationservice.entity.Facility;
import org.example.accommodationservice.entity.PriceTier;
import org.example.accommodationservice.entity.Unit;
import org.example.accommodationservice.entity.enums.UnitType;
import org.example.accommodationservice.exception.BadRequestException;
import org.example.accommodationservice.exception.ResourceNotFoundException;
import org.example.accommodationservice.integration.BookingClientFacade;
import org.example.accommodationservice.integration.BookingClientResult;
import org.example.accommodationservice.integration.IntegrationResultStatus;
import org.example.accommodationservice.mapper.AccommodationMapper;
import org.example.accommodationservice.repository.AvailabilityCalendarRepository;
import org.example.accommodationservice.repository.FacilityRepository;
import org.example.accommodationservice.repository.PriceTierRepository;
import org.example.accommodationservice.repository.UnitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AccommodationService {

    private final UnitRepository unitRepository;
    private final FacilityRepository facilityRepository;
    private final PriceTierRepository priceTierRepository;
    private final AvailabilityCalendarRepository availabilityCalendarRepository;
    private final AccommodationMapper accommodationMapper;
    private final BookingClientFacade bookingClientFacade;

    @Transactional
    public UnitResponse createUnit(CreateUnitRequest request) {
        Unit unit = Unit.builder()
                .name(request.getName().trim())
                .type(request.getType())
                .basePricePerNight(scale(request.getBasePricePerNight()))
                .address(toAddress(request.getAddress()))
                .facilities(resolveFacilities(request.getFacilityIds()))
                .build();

        return accommodationMapper.toUnitResponse(unitRepository.save(unit));
    }

    @Transactional(readOnly = true)
    public UnitResponse getUnitById(Long id) {
        return accommodationMapper.toUnitResponse(getUnitEntity(id));
    }

    @Transactional
    public UnitResponse updateUnit(Long id, UpdateUnitRequest request) {
        Unit unit = getUnitEntity(id);
        unit.setName(request.getName().trim());
        unit.setType(request.getType());
        unit.setBasePricePerNight(scale(request.getBasePricePerNight()));
        updateAddress(unit.getAddress(), request.getAddress());
        unit.setFacilities(resolveFacilities(request.getFacilityIds()));

        return accommodationMapper.toUnitResponse(unitRepository.save(unit));
    }

    @Transactional
    public void deleteUnit(Long id) {
        Unit unit = getUnitEntity(id);
        BookingClientResult<org.example.accommodationservice.dto.integration.RemoteUnitBookingSummaryResponse> bookingSummary =
                bookingClientFacade.getUnitBookingSummary(id);
        if (bookingSummary.getStatus() == IntegrationResultStatus.SERVICE_UNAVAILABLE) {
            throw new BadRequestException("Unit deletion is blocked because booking-service is currently unavailable.");
        }
        if (bookingSummary.isSuccess() && bookingSummary.getPayload().isHasActiveBookings()) {
            throw new BadRequestException("Unit cannot be deleted while active bookings still exist.");
        }
        unitRepository.delete(unit);
    }

    @Transactional(readOnly = true)
    public List<UnitResponse> searchUnits(String city, UnitType type, BigDecimal minPrice, BigDecimal maxPrice) {
        if (minPrice != null && maxPrice != null && maxPrice.compareTo(minPrice) < 0) {
            throw new BadRequestException("Maximum price must be greater than or equal to minimum price.");
        }

        return unitRepository.search(normalize(city), type, minPrice, maxPrice)
                .stream()
                .map(accommodationMapper::toUnitResponse)
                .toList();
    }

    @Transactional
    public FacilityResponse createFacility(CreateFacilityRequest request) {
        Facility facility = Facility.builder()
                .name(request.getName().trim())
                .fixedPriceIncrement(scale(request.getFixedPriceIncrement()))
                .build();

        return accommodationMapper.toFacilityResponse(facilityRepository.save(facility));
    }

    @Transactional(readOnly = true)
    public List<FacilityResponse> getFacilities() {
        return facilityRepository.findAll()
                .stream()
                .map(accommodationMapper::toFacilityResponse)
                .toList();
    }

    @Transactional
    public PriceTierResponse createPriceTier(CreatePriceTierRequest request) {
        validateRange(request.getStartDate(), request.getEndDate(), "Price tier end date must not be before start date.");

        Unit unit = getUnitEntity(request.getUnitId());
        ensureNoPriceTierOverlap(unit.getId(), request.getStartDate(), request.getEndDate());

        PriceTier priceTier = PriceTier.builder()
                .unit(unit)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .multiplier(scale(request.getMultiplier()))
                .build();

        return accommodationMapper.toPriceTierResponse(priceTierRepository.save(priceTier));
    }

    @Transactional
    public AvailabilityBlockResponse createAvailabilityBlock(CreateAvailabilityBlockRequest request) {
        validateRange(request.getBlockedFrom(), request.getBlockedTo(), "Blocked end date must not be before blocked start date.");

        Unit unit = getUnitEntity(request.getUnitId());
        if (availabilityCalendarRepository.existsOverlap(unit.getId(), request.getBlockedFrom(), request.getBlockedTo())) {
            throw new BadRequestException("Blocked interval overlaps with an existing calendar entry.");
        }

        AvailabilityCalendar block = AvailabilityCalendar.builder()
                .unit(unit)
                .blockedFrom(request.getBlockedFrom())
                .blockedTo(request.getBlockedTo())
                .reason(request.getReason().trim())
                .build();

        return accommodationMapper.toAvailabilityBlockResponse(availabilityCalendarRepository.save(block));
    }

    @Transactional(readOnly = true)
    public UnitPricePreviewResponse calculatePricePreview(Long unitId, LocalDate startDate, LocalDate endDate) {
        if (!endDate.isAfter(startDate)) {
            throw new BadRequestException("End date must be after start date.");
        }

        Unit unit = getUnitEntity(unitId);
        boolean blocked = availabilityCalendarRepository.findByUnitId(unitId)
                .stream()
                .anyMatch(entry -> !entry.getBlockedFrom().isAfter(endDate.minusDays(1))
                        && !entry.getBlockedTo().isBefore(startDate));

        if (blocked) {
            throw new BadRequestException("Selected interval is currently blocked for this unit.");
        }

        long nights = ChronoUnit.DAYS.between(startDate, endDate);
        BigDecimal baseAmount = BigDecimal.ZERO;
        BigDecimal facilitySurcharge = BigDecimal.ZERO;
        List<PriceTier> relevantPriceTiers = priceTierRepository.findByUnitIdAndEndDateGreaterThanEqualAndStartDateLessThanEqual(
                unitId,
                startDate,
                endDate.minusDays(1)
        );

        BigDecimal nightlyFacilityIncrement = unit.getFacilities().stream()
                .map(Facility::getFixedPriceIncrement)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        for (LocalDate date = startDate; date.isBefore(endDate); date = date.plusDays(1)) {
            LocalDate currentDate = date;
            BigDecimal multiplier = relevantPriceTiers.stream()
                    .filter(tier -> !currentDate.isBefore(tier.getStartDate()) && !currentDate.isAfter(tier.getEndDate()))
                    .map(PriceTier::getMultiplier)
                    .max(BigDecimal::compareTo)
                    .orElse(BigDecimal.ONE);

            baseAmount = baseAmount.add(unit.getBasePricePerNight().multiply(multiplier));
            facilitySurcharge = facilitySurcharge.add(nightlyFacilityIncrement);
        }

        return UnitPricePreviewResponse.builder()
                .unitId(unitId)
                .nights(nights)
                .baseAmount(scale(baseAmount))
                .facilitySurcharge(scale(facilitySurcharge))
                .totalAmount(scale(baseAmount.add(facilitySurcharge)))
                .build();
    }

    @Transactional(readOnly = true)
    public UnitAvailabilityStatusResponse getAvailabilityStatus(Long unitId, LocalDate date) {
        Unit unit = getUnitEntity(unitId);

        AvailabilityCalendar blockingEntry = availabilityCalendarRepository.findByUnitId(unitId)
                .stream()
                .filter(entry -> !date.isBefore(entry.getBlockedFrom()) && !date.isAfter(entry.getBlockedTo()))
                .findFirst()
                .orElse(null);

        BookingClientResult<org.example.accommodationservice.dto.integration.RemoteUnitOccupancyResponse> occupancyResult =
                bookingClientFacade.getUnitOccupancy(unitId, date);

        if (occupancyResult.getStatus() == IntegrationResultStatus.SERVICE_UNAVAILABLE) {
            throw new BadRequestException("Availability cannot be resolved because booking-service is currently unavailable.");
        }

        if (occupancyResult.isSuccess() && occupancyResult.getPayload().isOccupied()) {
            return UnitAvailabilityStatusResponse.builder()
                    .unitId(unitId)
                    .unitName(unit.getName())
                    .checkedDate(date)
                    .available(false)
                    .blockingReason("Occupied by booking " + occupancyResult.getPayload().getBookingId())
                    .build();
        }

        return UnitAvailabilityStatusResponse.builder()
                .unitId(unitId)
                .unitName(unit.getName())
                .checkedDate(date)
                .available(blockingEntry == null)
                .blockingReason(blockingEntry != null ? blockingEntry.getReason() : null)
                .build();
    }

    @Transactional(readOnly = true)
    public List<UnitFacilitySummaryResponse> getFacilitySummary() {
        return unitRepository.summarizeFacilities();
    }

    private Unit getUnitEntity(Long id) {
        return unitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Unit with id " + id + " was not found."));
    }

    private Set<Facility> resolveFacilities(Set<Long> facilityIds) {
        List<Facility> facilities = facilityRepository.findAllById(facilityIds);
        if (facilities.size() != facilityIds.size()) {
            throw new ResourceNotFoundException("One or more facilities were not found.");
        }

        return new LinkedHashSet<>(facilities);
    }

    private Address toAddress(AddressRequest request) {
        return Address.builder()
                .city(request.getCity().trim())
                .postalCode(request.getPostalCode().trim())
                .street(request.getStreet().trim())
                .country(request.getCountry().trim())
                .build();
    }

    private void updateAddress(Address address, AddressRequest request) {
        address.setCity(request.getCity().trim());
        address.setPostalCode(request.getPostalCode().trim());
        address.setStreet(request.getStreet().trim());
        address.setCountry(request.getCountry().trim());
    }

    private void validateRange(LocalDate startDate, LocalDate endDate, String message) {
        if (endDate.isBefore(startDate)) {
            throw new BadRequestException(message);
        }
    }

    private void ensureNoPriceTierOverlap(Long unitId, LocalDate startDate, LocalDate endDate) {
        boolean hasOverlap = priceTierRepository.findByUnitId(unitId)
                .stream()
                .anyMatch(existing -> !existing.getStartDate().isAfter(endDate) && !existing.getEndDate().isBefore(startDate));

        if (hasOverlap) {
            throw new BadRequestException("Price tier overlaps with an existing seasonal range.");
        }
    }

    private BigDecimal scale(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }

    private String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
}
