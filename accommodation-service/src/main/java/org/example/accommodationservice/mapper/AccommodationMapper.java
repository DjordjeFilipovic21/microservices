package org.example.accommodationservice.mapper;

import org.example.accommodationservice.dto.accommodation.AddressResponse;
import org.example.accommodationservice.dto.accommodation.AvailabilityBlockResponse;
import org.example.accommodationservice.dto.accommodation.FacilityResponse;
import org.example.accommodationservice.dto.accommodation.PriceTierResponse;
import org.example.accommodationservice.dto.accommodation.UnitResponse;
import org.example.accommodationservice.entity.Address;
import org.example.accommodationservice.entity.AvailabilityCalendar;
import org.example.accommodationservice.entity.Facility;
import org.example.accommodationservice.entity.PriceTier;
import org.example.accommodationservice.entity.Unit;
import org.springframework.stereotype.Component;

@Component
public class AccommodationMapper {

    public UnitResponse toUnitResponse(Unit unit) {
        return UnitResponse.builder()
                .id(unit.getId())
                .name(unit.getName())
                .type(unit.getType())
                .basePricePerNight(unit.getBasePricePerNight())
                .address(toAddressResponse(unit.getAddress()))
                .facilities(unit.getFacilities().stream().map(this::toFacilityResponse).toList())
                .build();
    }

    public AddressResponse toAddressResponse(Address address) {
        return AddressResponse.builder()
                .id(address.getId())
                .city(address.getCity())
                .postalCode(address.getPostalCode())
                .street(address.getStreet())
                .country(address.getCountry())
                .build();
    }

    public FacilityResponse toFacilityResponse(Facility facility) {
        return FacilityResponse.builder()
                .id(facility.getId())
                .name(facility.getName())
                .fixedPriceIncrement(facility.getFixedPriceIncrement())
                .build();
    }

    public PriceTierResponse toPriceTierResponse(PriceTier priceTier) {
        return PriceTierResponse.builder()
                .id(priceTier.getId())
                .unitId(priceTier.getUnit().getId())
                .startDate(priceTier.getStartDate())
                .endDate(priceTier.getEndDate())
                .multiplier(priceTier.getMultiplier())
                .build();
    }

    public AvailabilityBlockResponse toAvailabilityBlockResponse(AvailabilityCalendar block) {
        return AvailabilityBlockResponse.builder()
                .id(block.getId())
                .unitId(block.getUnit().getId())
                .blockedFrom(block.getBlockedFrom())
                .blockedTo(block.getBlockedTo())
                .reason(block.getReason())
                .build();
    }
}
