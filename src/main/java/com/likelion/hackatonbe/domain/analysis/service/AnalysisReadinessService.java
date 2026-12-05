package com.likelion.hackatonbe.domain.analysis.service;

import com.likelion.hackatonbe.core.time.TimeProvider;
import com.likelion.hackatonbe.domain.analysis.dto.AnalysisReadinessResponse;
import com.likelion.hackatonbe.domain.scratch.repository.ScratchEventRepository;
import java.time.Duration;
import java.time.ZoneOffset;
import org.springframework.stereotype.Service;

@Service
public class AnalysisReadinessService {
    private final ScratchEventRepository events;
    private final TimeProvider timeProvider;
    public AnalysisReadinessService(ScratchEventRepository events, TimeProvider timeProvider) {
        this.events=events; this.timeProvider=timeProvider;
    }
    public AnalysisReadinessResponse get(Long userId) {
        var now = timeProvider.now();
        long days = events.findAllByUserIdAndStartTsGreaterThanEqualAndStartTsLessThan(
                        userId, now.minus(Duration.ofDays(5)), now.plusSeconds(1))
                .stream().map(e -> e.getStartTs().atZone(ZoneOffset.UTC).toLocalDate()).distinct().count();
        String status = days == 0 ? "ONBOARDING" : days < 5 ? "COLLECTING" : "ANALYZED";
        boolean ready = days >= 2;
        return new AnalysisReadinessResponse(
                status, days, 2, ready, ready,
                ready
                        ? "최근 데이터를 바탕으로 긁음에 영향을 줄 수 있는 생활 습관을 분석합니다."
                        : "더 정확한 분석을 원하시면 5일 이상 워치를 착용해 주세요."
        );
    }
}
