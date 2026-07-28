package com.likelion.hackatonbe.domain.scratch;

import static org.assertj.core.api.Assertions.assertThat;

import com.likelion.hackatonbe.domain.scratch.dto.ScratchEventRequest;
import com.likelion.hackatonbe.domain.scratch.dto.ScratchIngestRequest;
import com.likelion.hackatonbe.domain.scratch.dto.ScratchIngestResponse;
import com.likelion.hackatonbe.domain.scratch.entity.WearPosition;
import com.likelion.hackatonbe.domain.scratch.repository.IngestBatchRepository;
import com.likelion.hackatonbe.domain.scratch.repository.ScratchEventRepository;
import com.likelion.hackatonbe.domain.scratch.service.ScratchIngestService;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ScratchIngestIntegrationTest {

    @Autowired
    private ScratchIngestService ingestService;

    @Autowired
    private ScratchEventRepository eventRepository;

    @Autowired
    private IngestBatchRepository batchRepository;

    @BeforeEach
    void cleanUp() {
        batchRepository.deleteAll();
        eventRepository.deleteAll();
    }

    @Test
    void sameIdempotencyKeyReturnsPreviousResult() {
        ScratchIngestRequest request = request("watch-event-1");

        ScratchIngestResponse first = ingestService.ingest(1L, "batch-1", true, request);
        ScratchIngestResponse retried = ingestService.ingest(1L, "batch-1", true, request);

        assertThat(first.accepted()).isEqualTo(1);
        assertThat(retried).isEqualTo(first);
        assertThat(eventRepository.count()).isEqualTo(1);
        assertThat(batchRepository.count()).isEqualTo(1);
    }

    @Test
    void sameClientEventWithNewBatchKeyIsDuplicate() {
        ScratchIngestRequest request = request("watch-event-1");

        ingestService.ingest(1L, "batch-1", true, request);
        ScratchIngestResponse second = ingestService.ingest(1L, "batch-2", true, request);

        assertThat(second.accepted()).isZero();
        assertThat(second.duplicated()).isEqualTo(1);
        assertThat(eventRepository.count()).isEqualTo(1);
    }

    private ScratchIngestRequest request(String clientEventId) {
        return new ScratchIngestRequest(
                10L,
                "1.0.0",
                1,
                1,
                List.of(new ScratchEventRequest(
                        clientEventId,
                        Instant.parse("2026-07-27T03:12:41.220Z"),
                        Instant.parse("2026-07-27T03:13:08.900Z"),
                        new BigDecimal("27.680"),
                        4,
                        new BigDecimal("0.91"),
                        11,
                        WearPosition.LEFT
                )),
                3600L
        );
    }
}
