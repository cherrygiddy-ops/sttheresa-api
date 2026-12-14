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
@Table(name = "marriage_records")
public class MarriageRecord extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "husband_id", nullable = false)
    private Member husband;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "wife_id", nullable = false)
    private Member wife;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parish_id", nullable = false)
    private Parish parish;

    @Column(nullable = false)
    private LocalDate marriageDate;

    @Column(length = 150)
    private String church;

    @Column(length = 150)
    private String officiatingMinister;

    @Column(length = 100, unique = true)
    private String registerNumber;

    @Column(length = 1000)
    private String remarks;
}
