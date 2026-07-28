package com.likelion.hackatonbe.domain.guardian.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.Instant;

@Entity(name = "access_audit_log")
public class AccessAuditLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "actor_id", nullable = false) private Long actorId;
    @Column(name = "subject_id", nullable = false) private Long subjectId;
    @Column(nullable = false, length = 60) private String action;
    @Column(name = "accessed_at", nullable = false) private Instant accessedAt;
    protected AccessAuditLog() {}
    public AccessAuditLog(Long actorId, Long subjectId, String action, Instant accessedAt) {
        this.actorId = actorId; this.subjectId = subjectId; this.action = action; this.accessedAt = accessedAt;
    }
}
