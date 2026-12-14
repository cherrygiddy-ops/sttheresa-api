package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.FinancialTransaction;
import com.stTheresaSystem.finance.repository.FinancialTransactionRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class FinancialTransactionService extends AbstractCrudService<FinancialTransaction> {

    public FinancialTransactionService(FinancialTransactionRepository repository) {
        super(repository);
    }
}
