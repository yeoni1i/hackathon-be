package com.likelion.hackatonbe.domain.environment.service;

import com.likelion.hackatonbe.core.time.TimeProvider;
import com.likelion.hackatonbe.domain.environment.dto.EnvironmentRequest;
import com.likelion.hackatonbe.domain.environment.dto.EnvironmentResponse;
import com.likelion.hackatonbe.domain.environment.entity.EnvironmentObservation;
import com.likelion.hackatonbe.domain.environment.repository.EnvironmentObservationRepository;
import com.likelion.hackatonbe.global.error.BusinessException;
import com.likelion.hackatonbe.global.error.ErrorCode;
import java.time.Duration;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EnvironmentService {

    private static final Duration STALE_AFTER = Duration.ofHours(6);

    private final EnvironmentObservationRepository repository;
    private final TimeProvider timeProvider;

    public EnvironmentService(EnvironmentObservationRepository repository, TimeProvider timeProvider) {
        this.repository = repository;
        this.timeProvider = timeProvider;
    }

    @Transactional
    public EnvironmentResponse save(EnvironmentRequest request) {
        EnvironmentObservation saved = repository.save(new EnvironmentObservation(
                request.gridX(), request.gridY(), request.districtLabel(),
                request.temperature(), request.humidity(), request.pm25(),
                request.observedAt(), timeProvider.now()
        ));
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public EnvironmentResponse latest(Integer gridX, Integer gridY, boolean allowStale) {
        EnvironmentObservation observation = repository
                .findFirstByGridXAndGridYOrderByObservedAtDesc(gridX, gridY)
                .orElseThrow(() -> new BusinessException(ErrorCode.ENVIRONMENT_DATA_STALE));
        boolean stale = Duration.between(observation.getObservedAt(), timeProvider.now()).compareTo(STALE_AFTER) > 0;
        if (stale && !allowStale) {
            throw new BusinessException(ErrorCode.ENVIRONMENT_DATA_STALE);
        }
        return toResponse(observation);
    }

    private EnvironmentResponse toResponse(EnvironmentObservation value) {
        boolean stale = Duration.between(value.getObservedAt(), timeProvider.now()).compareTo(STALE_AFTER) > 0;
        return new EnvironmentResponse(
                value.getId(), value.getGridX(), value.getGridY(), value.getDistrictLabel(),
                value.getTemperature(), value.getHumidity(), value.getPm25(), value.getObservedAt(), stale
        );
    }
}
