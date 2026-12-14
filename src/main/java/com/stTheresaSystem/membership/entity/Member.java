package com.stTheresaSystem.membership.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import com.stTheresaSystem.organization.entity.SubParish;
import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "members",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_member_national_id",
                        columnNames = "national_id"
                )
        }
)
public class Member extends StatusEntity {

    @Column(name = "national_id", nullable = false, length = 50)
    private String nationalId;

    @Column(nullable = false, length = 200)
    private String fullName;

    @Column(nullable = false, length = 30)
    private String phoneNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sub_parish_id", nullable = false)
    private SubParish subParish;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "small_christian_community_id", nullable = false)
    private SmallChristianCommunity smallChristianCommunity;
}