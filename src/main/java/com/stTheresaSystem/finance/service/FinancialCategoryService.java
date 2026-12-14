package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.FinancialCategory;
import com.stTheresaSystem.finance.repository.FinancialCategoryRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class FinancialCategoryService extends AbstractCrudService<FinancialCategory> {

    public FinancialCategoryService(FinancialCategoryRepository repository) {
        super(repository);
    }
}
