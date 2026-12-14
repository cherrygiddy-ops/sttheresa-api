package com.stTheresaSystem.membership.entity;

import com.stTheresaSystem.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(
    name = "family_members",
    indexes = {
        @Index(name = "idx_family_member_family", columnList = "family_id"),
        @Index(name = "idx_family_member_member", columnList = "member_id")
    }
)
public class FamilyMember extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "family_id", nullable = false)
    private Family family;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(nullable = false, length = 50)
    private String relationship;

    @Column(nullable = false)
    private LocalDate joinedDate;

    private LocalDate leftDate;

    @Column(nullable = false)
    private boolean current = true;
}
