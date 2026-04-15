package org.example.advanturesservice.repository;

import org.example.advanturesservice.entity.Adventure;
import org.example.advanturesservice.entity.enums.AdventureDifficulty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface AdventureRepository extends JpaRepository<Adventure, Long> {

    @Query("""
            select a from Adventure a
            where (:difficulty is null or a.difficulty = :difficulty)
              and (:categoryId is null or a.category.id = :categoryId)
              and (:maxPrice is null or a.basePrice <= :maxPrice)
            """)
    List<Adventure> search(@Param("difficulty") AdventureDifficulty difficulty,
                           @Param("categoryId") Long categoryId,
                           @Param("maxPrice") BigDecimal maxPrice);
}

