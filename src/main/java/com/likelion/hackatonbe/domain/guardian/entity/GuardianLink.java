package com.likelion.hackatonbe.domain.guardian.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.Instant;

@Entity
@Table(name = "guardian_link", uniqueConstraints = @UniqueConstraint(
        name = "uk_guardian_child", columnNames = {"guardian_id", "child_id"}))
public class GuardianLink {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "guardian_id", nullable = false) private Long guardianId;
    @Column(name = "child_id", nullable = false) private Long childId;
    @Column(name = "legal_consent_id") private Long legalConsentId;
    @Column(nullable = false) private boolean timelineRead;
    @Column(nullable = false) private boolean active;
    @Column(name = "created_at", nullable = false) private Instant createdAt;

    protected GuardianLink() {}

    public GuardianLink(Long guardianId, Long childId, Long legalConsentId, boolean timelineRead, Instant createdAt) {
        this.guardianId = guardianId;
        this.childId = childId;
        this.legalConsentId = legalConsentId;
        this.timelineRead = timelineRead;
        this.active = true;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public Long getGuardianId() { return guardianId; }
    public Long getChildId() { return childId; }
    public boolean canReadTimeline() { return active && timelineRead; }
}
