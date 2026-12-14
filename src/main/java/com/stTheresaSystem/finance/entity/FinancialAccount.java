package com.stTheresaSystem.finance.entity;

import com.stTheresaSystem.common.entity.StatusEntity;
import com.stTheresaSystem.finance.enums.AccountType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "financial_accounts")
public class FinancialAccount extends StatusEntity {

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AccountType type;

    @Column(length = 100)
    private String institution;

    @Column(length = 100)
    private String accountNumber;

    @Column(length = 30)
    private String phoneNumber;

    @Column(nullable = false, length = 3)
    private String currency = "KES";
}
