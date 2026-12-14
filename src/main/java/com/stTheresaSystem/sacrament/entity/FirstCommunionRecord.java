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
@Table(name = "first_communion_records")
public class FirstCommunionRecord extends AuditableEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false, unique = true)
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parish_id", nullable = false)
    private Parish parish;

    @Column(nullable = false)
    private LocalDate communionDate;

    @Column(length = 150)
    private String church;

    @Column(length = 150)
    private String ministerName;

    @Column(length = 100, unique = true)
    private String registerNumber;

    @Column(length = 1000)
    private String remarks;
}
