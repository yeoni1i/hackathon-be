package com.likelion.hackatonbe.domain.analysis.dto;
public record AnalysisReadinessResponse(
        String status, long observedDays, long requiredDays,
        boolean triggerAnalysisEnabled, boolean predictionEnabled, String message
) {}
