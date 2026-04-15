package org.example.accommodationservice.repository;

import org.example.accommodationservice.entity.Unit;
import org.example.accommodationservice.entity.enums.UnitType;
import org.example.accommodationservice.dto.accommodation.UnitFacilitySummaryResponse;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface UnitRepository extends JpaRepository<Unit, Long> {

    @Override
    @EntityGraph(attributePaths = {"address", "facilities"})
    Optional<Unit> findById(Long id);

    @Query("""
            select distinct u
            from Unit u
            join u.address a
            left join fetch u.facilities f
            where (:city is null or lower(a.city) like lower(concat('%', :city, '%')))
              and (:type is null or u.type = :type)
              and (:minPrice is null or u.basePricePerNight >= :minPrice)
              and (:maxPrice is null or u.basePricePerNight <= :maxPrice)
            """)
    List<Unit> search(@Param("city") String city,
                      @Param("type") UnitType type,
                      @Param("minPrice") BigDecimal minPrice,
                      @Param("maxPrice") BigDecimal maxPrice);

    @Query("""
            select new org.example.accommodationservice.dto.accommodation.UnitFacilitySummaryResponse(
                u.id,
                u.name,
                a.city,
                count(f.id),
                coalesce(sum(f.fixedPriceIncrement), 0)
            )
            from Unit u
            join u.address a
            left join u.facilities f
            group by u.id, u.name, a.city
            order by count(f.id) desc, u.name asc
            """)
    List<UnitFacilitySummaryResponse> summarizeFacilities();
}
