package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.RemittanceEntry;
import com.stTheresaSystem.finance.repository.RemittanceEntryRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class RemittanceEntryService extends AbstractCrudService<RemittanceEntry> {

    public RemittanceEntryService(RemittanceEntryRepository repository) {
        super(repository);
    }
}
