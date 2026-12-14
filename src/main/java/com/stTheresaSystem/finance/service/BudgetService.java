package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.Budget;
import com.stTheresaSystem.finance.repository.BudgetRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class BudgetService extends AbstractCrudService<Budget> {

    public BudgetService(BudgetRepository repository) {
        super(repository);
    }
}
