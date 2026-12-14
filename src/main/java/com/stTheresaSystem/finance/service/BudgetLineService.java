package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.BudgetLine;
import com.stTheresaSystem.finance.repository.BudgetLineRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class BudgetLineService extends AbstractCrudService<BudgetLine> {

    public BudgetLineService(BudgetLineRepository repository) {
        super(repository);
    }
}
