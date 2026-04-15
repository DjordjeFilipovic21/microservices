package org.example.advanturesservice.repository;

import org.example.advanturesservice.entity.AdventureCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdventureCategoryRepository extends JpaRepository<AdventureCategory, Long> {
    Optional<AdventureCategory> findByNameIgnoreCase(String name);
}

