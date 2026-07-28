package com.likelion.hackatonbe.domain.community.controller;

import com.likelion.hackatonbe.domain.community.repository.CommunityGroupRepository;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/community")
public class CommunityController {
    private static final int K_ANONYMITY_MINIMUM = 20;
    private final CommunityGroupRepository groups;
    public CommunityController(CommunityGroupRepository groups) { this.groups=groups; }
    @GetMapping("/groups/recommended")
    public List<GroupResponse> recommended() {
        return groups.findAllByActiveTrueAndMemberCountGreaterThanEqual(K_ANONYMITY_MINIMUM)
                .stream().map(g -> new GroupResponse(g.getId(), g.getName(), g.getMemberCount())).toList();
    }
    public record GroupResponse(Long id, String name, Integer memberCount) {}
}
