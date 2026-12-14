package com.stTheresaSystem.pastoral.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import com.stTheresaSystem.pastoral.enums.ProgrammeStatus;
import com.stTheresaSystem.organization.entity.Parish;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "pastoral_programmes")
public class PastoralProgramme extends StatusEntity {

    @Column(nullable = false, length = 150)
    private String name;

    @Column(unique = true, length = 50)
    private String code;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parish_id", nullable = false)
    private Parish parish;

    @Column(nullable = false)
    private LocalDate startDate;

    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ProgrammeStatus status = ProgrammeStatus.PLANNED;

    @Column(length = 1000)
    private String objectives;

    @Column(length = 150)
    private String coordinator;
}
