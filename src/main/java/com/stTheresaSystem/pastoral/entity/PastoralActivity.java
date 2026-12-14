package com.stTheresaSystem.pastoral.entity;

import com.stTheresaSystem.common.entity.AuditableEntity;
import com.stTheresaSystem.pastoral.enums.ActivityStatus;
import com.stTheresaSystem.organization.entity.Parish;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "pastoral_activities")
public class PastoralActivity extends AuditableEntity {

    @Column(nullable = false, length = 150)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parish_id", nullable = false)
    private Parish parish;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private PastoralGroup group;

    @Column(nullable = false)
    private LocalDateTime startDateTime;

    private LocalDateTime endDateTime;

    @Column(length = 150)
    private String venue;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ActivityStatus status = ActivityStatus.PLANNED;

    private Integer expectedAttendance;

    private Integer actualAttendance;
}
