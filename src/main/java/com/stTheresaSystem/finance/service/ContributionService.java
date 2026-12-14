package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.Contribution;
import com.stTheresaSystem.finance.repository.ContributionRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class ContributionService extends AbstractCrudService<Contribution> {

    public ContributionService(ContributionRepository repository) {
        super(repository);
    }
}
