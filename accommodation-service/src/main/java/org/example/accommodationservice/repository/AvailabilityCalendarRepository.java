package org.example.accommodationservice.repository;

import org.example.accommodationservice.entity.AvailabilityCalendar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface AvailabilityCalendarRepository extends JpaRepository<AvailabilityCalendar, Long> {

    List<AvailabilityCalendar> findByUnitId(Long unitId);

    @Query("""
            select case when count(ac) > 0 then true else false end
            from AvailabilityCalendar ac
            where ac.unit.id = :unitId
              and ac.blockedFrom <= :blockedTo
              and ac.blockedTo >= :blockedFrom
            """)
    boolean existsOverlap(@Param("unitId") Long unitId,
                          @Param("blockedFrom") LocalDate blockedFrom,
                          @Param("blockedTo") LocalDate blockedTo);
}
