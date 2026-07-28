package com.likelion.hackatonbe.domain.environment.repository;

import com.likelion.hackatonbe.domain.environment.entity.EnvironmentObservation;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnvironmentObservationRepository extends JpaRepository<EnvironmentObservation, Long> {
    Optional<EnvironmentObservation> findFirstByGridXAndGridYOrderByObservedAtDesc(Integer gridX, Integer gridY);
}
