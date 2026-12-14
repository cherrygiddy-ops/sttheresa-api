package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.JournalEntry;
import com.stTheresaSystem.finance.repository.JournalEntryRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class JournalEntryService extends AbstractCrudService<JournalEntry> {

    public JournalEntryService(JournalEntryRepository repository) {
        super(repository);
    }
}
