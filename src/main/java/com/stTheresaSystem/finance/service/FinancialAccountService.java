package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.FinancialAccount;
import com.stTheresaSystem.finance.repository.FinancialAccountRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class FinancialAccountService extends AbstractCrudService<FinancialAccount> {

    public FinancialAccountService(FinancialAccountRepository repository) {
        super(repository);
    }
}
