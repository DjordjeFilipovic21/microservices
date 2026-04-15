package org.example.advanturesservice.repository;

import org.example.advanturesservice.entity.Certification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CertificationRepository extends JpaRepository<Certification, Long> {

    List<Certification> findByGuideIdAndExpirationDateGreaterThanEqual(Long guideId, LocalDate date);
}

