package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.Remittance;
import com.stTheresaSystem.finance.repository.RemittanceRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class RemittanceService extends AbstractCrudService<Remittance> {

    public RemittanceService(RemittanceRepository repository) {
        super(repository);
    }
}
