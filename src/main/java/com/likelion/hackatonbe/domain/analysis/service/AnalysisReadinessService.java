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
                        userId, now.minus(Duration.ofDays(30)), now.plusSeconds(1))
                .stream().map(e -> e.getStartTs().atZone(ZoneOffset.UTC).toLocalDate()).distinct().count();
        String status = days == 0 ? "ONBOARDING" : days < 7 ? "COLLECTING" : days < 14 ? "OBSERVING" : "ANALYZED";
        boolean ready = days >= 14;
        return new AnalysisReadinessResponse(
                status, days, 14, ready, ready,
                ready ? "상관 분석을 실행할 수 있습니다. 결과는 인과가 아닌 연관성입니다."
                      : "최소 14일의 유효 착용 데이터가 필요합니다."
        );
    }
}
