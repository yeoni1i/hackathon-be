package com.likelion.hackatonbe.domain.guardian.controller;

import com.likelion.hackatonbe.domain.guardian.dto.GuardianLinkRequest;
import com.likelion.hackatonbe.domain.guardian.service.GuardianService;
import com.likelion.hackatonbe.domain.scratch.dto.DailyScratchResponse;
import com.likelion.hackatonbe.domain.scratch.service.DailyScratchService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
public class GuardianController {
    private final GuardianService guardians;
    private final DailyScratchService reports;
    public GuardianController(GuardianService guardians, DailyScratchService reports) {
        this.guardians = guardians; this.reports = reports;
    }
    @PostMapping("/guardians/links")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Long> link(
            @RequestHeader("X-User-Id") Long guardianId,
            @Valid @RequestBody GuardianLinkRequest request
    ) {
        return Map.of("id", guardians.link(guardianId, request));
    }
    @GetMapping("/children/{childId}/timeline")
    public DailyScratchResponse timeline(
            @RequestHeader("X-User-Id") Long guardianId,
            @PathVariable Long childId,
            @RequestParam LocalDate date,
            @RequestParam(defaultValue = "Asia/Seoul") String timezone
    ) {
        guardians.authorizeTimeline(guardianId, childId);
        return reports.getDaily(childId, date, ZoneId.of(timezone));
    }
}
