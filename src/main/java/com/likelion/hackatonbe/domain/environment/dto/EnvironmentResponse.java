package com.likelion.hackatonbe.domain.environment.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record EnvironmentResponse(
        Long id,
        Integer gridX,
        Integer gridY,
        String districtLabel,
        BigDecimal temperature,
        BigDecimal humidity,
        BigDecimal pm25,
        Instant observedAt,
        boolean stale
) {
}
