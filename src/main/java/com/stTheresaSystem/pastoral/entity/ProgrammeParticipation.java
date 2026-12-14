package com.stTheresaSystem.pastoral.entity;

import com.stTheresaSystem.common.entity.BaseEntity;
import com.stTheresaSystem.pastoral.enums.ParticipationStatus;
import com.stTheresaSystem.membership.entity.Member;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(
    name = "programme_participations",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_programme_member",
            columnNames = {"programme_id", "member_id"}
        )
    }
)
public class ProgrammeParticipation extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "programme_id", nullable = false)
    private PastoralProgramme programme;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(nullable = false)
    private LocalDate registrationDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ParticipationStatus status = ParticipationStatus.REGISTERED;

    @Column(length = 500)
    private String remarks;
}
