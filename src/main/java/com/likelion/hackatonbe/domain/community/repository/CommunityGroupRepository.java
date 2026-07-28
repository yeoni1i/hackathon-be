package com.likelion.hackatonbe.domain.community.repository;
import com.likelion.hackatonbe.domain.community.entity.CommunityGroup;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CommunityGroupRepository extends JpaRepository<CommunityGroup, Long> {
    List<CommunityGroup> findAllByActiveTrueAndMemberCountGreaterThanEqual(Integer minimum);
}
