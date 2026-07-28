package com.likelion.hackatonbe.domain.environment.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.Instant;

public record EnvironmentRequest(
        @NotNull Integer gridX,
        @NotNull Integer gridY,
        @NotBlank String districtLabel,
        @NotNull BigDecimal temperature,
        @NotNull @DecimalMin("0") @DecimalMax("100") BigDecimal humidity,
        @DecimalMin("0") BigDecimal pm25,
        @NotNull Instant observedAt
) {
}
