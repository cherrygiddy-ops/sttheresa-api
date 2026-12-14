package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import com.stTheresaSystem.finance.enums.AccountClass;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ledger_accounts")
public class LedgerAccount extends StatusEntity {

    @Column(nullable = false, unique = true, length = 30)
    private String accountCode;

    @Column(nullable = false, length = 150)
    private String accountName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private AccountClass accountClass;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_account_id")
    private LedgerAccount parentAccount;

    @Column(nullable = false)
    private boolean systemAccount = false;

    @Column(length = 500)
    private String description;
}
