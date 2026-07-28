package com.likelion.hackatonbe.domain.community.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "community_group")
public class CommunityGroup {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 80) private String name;
    @Column(name = "member_count", nullable = false) private Integer memberCount;
    @Column(nullable = false) private boolean active;
    protected CommunityGroup() {}
    public CommunityGroup(String name, Integer memberCount) {
        this.name=name; this.memberCount=memberCount; this.active=true;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getMemberCount() { return memberCount; }
}
