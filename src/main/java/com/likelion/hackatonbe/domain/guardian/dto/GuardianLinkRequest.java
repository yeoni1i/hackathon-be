package com.likelion.hackatonbe.domain.guardian.dto;
import jakarta.validation.constraints.NotNull;
public record GuardianLinkRequest(
        @NotNull Long childId,
        boolean childUnder14,
        Long legalConsentId,
        boolean timelineRead
) {}
