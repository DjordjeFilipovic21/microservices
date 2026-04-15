package org.example.advanturesservice.repository;

import org.example.advanturesservice.entity.GuideProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface GuideProfileRepository extends JpaRepository<GuideProfile, Long> {

    Optional<GuideProfile> findByEmailIgnoreCase(String email);

    @Query("""
            select distinct g from GuideProfile g
            left join GuideLanguage gl on gl.guide = g
            left join Language l on l = gl.language
            where (:minRating is null or g.rating >= :minRating)
              and (:language is null or lower(l.name) = lower(:language))
            """)
    List<GuideProfile> search(@Param("language") String language, @Param("minRating") BigDecimal minRating);

    @Query("""
            select distinct g from GuideProfile g
            join GuideLanguage gl on gl.guide = g
            join Language l on l = gl.language
            join Certification c on c.guide = g
            where lower(l.name) = lower(:language)
              and g.rating >= :minRating
              and c.expirationDate >= :onDate
            order by g.rating desc, g.fullName asc
            """)
    List<GuideProfile> findCertifiedGuidesByLanguageAndRating(@Param("language") String language,
                                                              @Param("minRating") BigDecimal minRating,
                                                              @Param("onDate") LocalDate onDate);
}

