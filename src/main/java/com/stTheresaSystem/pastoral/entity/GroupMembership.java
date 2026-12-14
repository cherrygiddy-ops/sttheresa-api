package com.stTheresaSystem.pastoral.entity;

import com.stTheresaSystem.common.entity.BaseEntity;
import com.stTheresaSystem.membership.entity.Member;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(
    name = "group_memberships",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_group_member",
            columnNames = {"group_id", "member_id"}
        )
    }
)
public class GroupMembership extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private PastoralGroup group;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(length = 100)
    private String position;

    @Column(nullable = false)
    private LocalDate joinedDate;

    private LocalDate leftDate;

    @Column(nullable = false)
    private boolean active = true;
}
