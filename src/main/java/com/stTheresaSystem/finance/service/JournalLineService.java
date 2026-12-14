package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.JournalLine;
import com.stTheresaSystem.finance.repository.JournalLineRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class JournalLineService extends AbstractCrudService<JournalLine> {

    public JournalLineService(JournalLineRepository repository) {
        super(repository);
    }
}
