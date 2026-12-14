package com.stTheresaSystem.administration.entity;

import com.stTheresaSystem.common.entity.BaseEntity;
import com.stTheresaSystem.administration.enums.AuditAction;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "audit_logs")
public class AuditLog extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private SystemUser user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private AuditAction action;

    @Column(nullable = false, length = 120)
    private String entityName;

    @Column(length = 100)
    private String entityId;

    @Column(length = 1000)
    private String description;

    @Column(length = 50)
    private String ipAddress;

    @Column(length = 500)
    private String userAgent;
}
