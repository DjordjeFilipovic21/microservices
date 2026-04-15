package org.example.advanturesservice.repository;

import org.example.advanturesservice.entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findByAdventureIdAndStartTimeGreaterThanEqualAndEndTimeLessThanEqual(Long adventureId,
                                                                                         LocalDateTime from,
                                                                                         LocalDateTime to);
}

