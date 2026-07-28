package com.likelion.hackatonbe.domain.guardian.repository;
import com.likelion.hackatonbe.domain.guardian.entity.GuardianLink;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
public interface GuardianLinkRepository extends JpaRepository<GuardianLink, Long> {
    Optional<GuardianLink> findByGuardianIdAndChildId(Long guardianId, Long childId);
}
