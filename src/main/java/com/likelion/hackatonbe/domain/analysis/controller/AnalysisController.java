package com.likelion.hackatonbe.domain.analysis.controller;
import com.likelion.hackatonbe.domain.analysis.dto.AnalysisReadinessResponse;
import com.likelion.hackatonbe.domain.analysis.service.AnalysisReadinessService;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/v1/analysis")
public class AnalysisController {
    private final AnalysisReadinessService service;
    public AnalysisController(AnalysisReadinessService service) { this.service=service; }
    @GetMapping("/readiness")
    public AnalysisReadinessResponse readiness(@RequestHeader("X-User-Id") Long userId) {
        return service.get(userId);
    }
}
