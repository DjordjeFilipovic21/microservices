package org.example.advanturesservice.repository;

import org.example.advanturesservice.entity.AdventureReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AdventureReviewRepository extends JpaRepository<AdventureReview, Long> {

    @Query("select avg(r.rating) from AdventureReview r where r.adventure.id = :adventureId")
    Optional<Double> getAverageRating(@Param("adventureId") Long adventureId);

    long countByAdventureId(Long adventureId);
}

