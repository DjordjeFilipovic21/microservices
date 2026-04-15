package org.example.advanturesservice.repository;

import org.example.advanturesservice.entity.GuideProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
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
}

