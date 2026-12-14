package com.stTheresaSystem.sacrament.entity;

import com.stTheresaSystem.common.entity.AuditableEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(
    name = "sacrament_certificates",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_certificate_number",
            columnNames = "certificate_number"
        )
    }
)
public class SacramentCertificate extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sacrament_type_id", nullable = false)
    private SacramentType sacramentType;

    @Column(name = "record_id", nullable = false)
    private java.util.UUID recordId;

    @Column(name = "certificate_number", nullable = false, length = 100)
    private String certificateNumber;

    @Column(nullable = false)
    private LocalDate issueDate;

    @Column(length = 100)
    private String issuedBy;

    @Column(length = 500)
    private String remarks;
}
