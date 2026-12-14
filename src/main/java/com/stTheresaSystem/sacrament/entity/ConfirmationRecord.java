package com.stTheresaSystem.sacrament.entity;

import com.stTheresaSystem.common.entity.AuditableEntity;
import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.organization.entity.Parish;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "confirmation_records")
public class ConfirmationRecord extends AuditableEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false, unique = true)
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parish_id", nullable = false)
    private Parish parish;

    @Column(nullable = false)
    private LocalDate confirmationDate;

    @Column(length = 150)
    private String church;

    @Column(length = 150)
    private String bishopName;

    @Column(length = 150)
    private String sponsorName;

    @Column(length = 100, unique = true)
    private String registerNumber;

    @Column(length = 1000)
    private String remarks;
}
