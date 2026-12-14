package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.Fund;
import com.stTheresaSystem.finance.repository.FundRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class FundService extends AbstractCrudService<Fund> {

    public FundService(FundRepository repository) {
        super(repository);
    }
}
