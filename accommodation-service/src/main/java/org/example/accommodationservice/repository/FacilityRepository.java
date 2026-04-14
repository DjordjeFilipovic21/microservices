package org.example.accommodationservice.repository;

import org.example.accommodationservice.entity.Facility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacilityRepository extends JpaRepository<Facility, Long> {
}
