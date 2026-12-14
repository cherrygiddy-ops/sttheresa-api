package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.LedgerAccount;
import com.stTheresaSystem.finance.repository.LedgerAccountRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class LedgerAccountService extends AbstractCrudService<LedgerAccount> {

    public LedgerAccountService(LedgerAccountRepository repository) {
        super(repository);
    }
}
