package com.stTheresaSystem.pastoral.entity;

import com.stTheresaSystem.common.entity.AuditableEntity;
import com.stTheresaSystem.organization.entity.Parish;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "pastoral_events")
public class PastoralEvent extends AuditableEntity {

    @Column(nullable = false, length = 150)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parish_id", nullable = false)
    private Parish parish;

    @Column(nullable = false)
    private LocalDateTime startDateTime;

    private LocalDateTime endDateTime;

    @Column(length = 150)
    private String venue;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private boolean cancelled = false;

    private Integer expectedAttendance;
}
