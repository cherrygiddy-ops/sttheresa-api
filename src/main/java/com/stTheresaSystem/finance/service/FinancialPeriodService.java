package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.FinancialPeriod;
import com.stTheresaSystem.finance.repository.FinancialPeriodRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class FinancialPeriodService extends AbstractCrudService<FinancialPeriod> {

    public FinancialPeriodService(FinancialPeriodRepository repository) {
        super(repository);
    }
}
