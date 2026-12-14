package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.AuditableEntity;
import com.stTheresaSystem.finance.enums.JournalStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "journal_entries")
public class JournalEntry extends AuditableEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String reference;

    @Column(nullable = false)
    private LocalDate entryDate;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private JournalStatus status = JournalStatus.DRAFT;

    private LocalDateTime postedAt;

    private String postedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reversal_of_id")
    private JournalEntry reversalOf;
}
