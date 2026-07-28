package com.likelion.hackatonbe.domain.guardian.service;

import com.likelion.hackatonbe.core.time.TimeProvider;
import com.likelion.hackatonbe.domain.guardian.dto.GuardianLinkRequest;
import com.likelion.hackatonbe.domain.guardian.entity.AccessAuditLog;
import com.likelion.hackatonbe.domain.guardian.entity.GuardianLink;
import com.likelion.hackatonbe.domain.guardian.repository.AccessAuditLogRepository;
import com.likelion.hackatonbe.domain.guardian.repository.GuardianLinkRepository;
import com.likelion.hackatonbe.global.error.BusinessException;
import com.likelion.hackatonbe.global.error.ErrorCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GuardianService {
    private final GuardianLinkRepository links;
    private final AccessAuditLogRepository audits;
    private final TimeProvider timeProvider;
    public GuardianService(GuardianLinkRepository links, AccessAuditLogRepository audits, TimeProvider timeProvider) {
        this.links = links; this.audits = audits; this.timeProvider = timeProvider;
    }
    @Transactional
    public Long link(Long guardianId, GuardianLinkRequest request) {
        if (request.childUnder14() && request.legalConsentId() == null) {
            throw new BusinessException(ErrorCode.LEGAL_CONSENT_REQUIRED);
        }
        return links.save(new GuardianLink(
                guardianId, request.childId(), request.legalConsentId(), request.timelineRead(), timeProvider.now()
        )).getId();
    }
    @Transactional
    public void authorizeTimeline(Long guardianId, Long childId) {
        GuardianLink link = links.findByGuardianIdAndChildId(guardianId, childId)
                .filter(GuardianLink::canReadTimeline)
                .orElseThrow(() -> new BusinessException(ErrorCode.GUARDIAN_ACCESS_DENIED));
        audits.save(new AccessAuditLog(guardianId, link.getChildId(), "READ_CHILD_TIMELINE", timeProvider.now()));
    }
}
