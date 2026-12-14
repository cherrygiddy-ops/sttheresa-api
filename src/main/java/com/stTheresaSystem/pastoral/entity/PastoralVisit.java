package com.stTheresaSystem.pastoral.entity;

import com.stTheresaSystem.common.entity.AuditableEntity;
import com.stTheresaSystem.pastoral.enums.VisitType;
import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.membership.entity.Family;
import com.stTheresaSystem.organization.entity.Parish;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "pastoral_visits")
public class PastoralVisit extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parish_id", nullable = false)
    private Parish parish;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id")
    private Family family;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private VisitType visitType;

    @Column(nullable = false)
    private LocalDate visitDate;

    @Column(length = 150)
    private String visitedBy;

    @Column(length = 500)
    private String purpose;

    @Column(length = 2000)
    private String outcome;

    private LocalDateTime nextVisitDate;

    @Column(length = 500)
    private String followUpNotes;
}
