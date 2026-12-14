package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.AuditableEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(
    name = "receipts",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_receipt_number",
            columnNames = "receipt_number"
        )
    }
)
public class Receipt extends AuditableEntity {

    @Column(name = "receipt_number", nullable = false, length = 60)
    private String receiptNumber;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "transaction_id", nullable = false, unique = true)
    private FinancialTransaction transaction;

    @Column(nullable = false)
    private LocalDateTime issuedAt;

    @Column(length = 100)
    private String issuedBy;

    @Column(length = 500)
    private String remarks;
}
