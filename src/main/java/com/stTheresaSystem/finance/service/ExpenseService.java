package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.Expense;
import com.stTheresaSystem.finance.repository.ExpenseRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class ExpenseService extends AbstractCrudService<Expense> {

    public ExpenseService(ExpenseRepository repository) {
        super(repository);
    }
}
