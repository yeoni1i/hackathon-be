package com.likelion.hackatonbe.domain.guardian.repository;
import com.likelion.hackatonbe.domain.guardian.entity.AccessAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AccessAuditLogRepository extends JpaRepository<AccessAuditLog, Long> {}
