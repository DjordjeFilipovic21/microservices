package org.example.advanturesservice.repository;

import org.example.advanturesservice.entity.GearRequirement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GearRequirementRepository extends JpaRepository<GearRequirement, Long> {

    List<GearRequirement> findByAdventureId(Long adventureId);
}

