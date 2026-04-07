package org.example.bookingservice.repository;

import org.example.bookingservice.entity.CancellationPolicy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CancellationPolicyRepository extends JpaRepository<CancellationPolicy, Long> {
}
