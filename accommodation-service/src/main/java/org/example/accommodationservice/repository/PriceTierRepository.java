package org.example.accommodationservice.repository;

import org.example.accommodationservice.entity.PriceTier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PriceTierRepository extends JpaRepository<PriceTier, Long> {

    List<PriceTier> findByUnitId(Long unitId);

    List<PriceTier> findByUnitIdAndEndDateGreaterThanEqualAndStartDateLessThanEqual(Long unitId,
                                                                                     LocalDate startDate,
                                                                                     LocalDate endDate);
}
