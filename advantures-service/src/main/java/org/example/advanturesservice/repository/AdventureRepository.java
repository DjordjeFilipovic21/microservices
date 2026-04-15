package org.example.advanturesservice.repository;

import org.example.advanturesservice.entity.Adventure;
import org.example.advanturesservice.entity.enums.AdventureDifficulty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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

    @Query("""
            select a from Adventure a
            join TimeSlot ts on ts.adventure.id = a.id
            left join AdventureReview r on r.adventure.id = a.id
            where (:fromDateTime is null or ts.startTime >= :fromDateTime)
              and (:toDateTime is null or ts.endTime <= :toDateTime)
            group by a
            having (:minAverageRating is null or avg(r.rating) >= :minAverageRating)
            order by count(distinct ts.id) desc, a.basePrice asc
            """)
    List<Adventure> findPopularAdventures(@Param("fromDateTime") LocalDateTime fromDateTime,
                                          @Param("toDateTime") LocalDateTime toDateTime,
                                          @Param("minAverageRating") Double minAverageRating);
}

