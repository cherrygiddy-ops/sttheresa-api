package com.stTheresaSystem.pastoral.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import com.stTheresaSystem.pastoral.enums.GroupType;
import com.stTheresaSystem.organization.entity.Parish;
import com.stTheresaSystem.organization.entity.SubParish;
import com.stTheresaSystem.organization.entity.SmallChristianCommunity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "pastoral_groups")
public class PastoralGroup extends StatusEntity {

    @Column(nullable = false, length = 150)
    private String name;

    @Column(unique = true, length = 50)
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private GroupType groupType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parish_id", nullable = false)
    private Parish parish;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_parish_id")
    private SubParish subParish;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scc_id")
    private SmallChristianCommunity smallChristianCommunity;

    @Column(length = 500)
    private String description;

    @Column(length = 150)
    private String meetingVenue;
}
