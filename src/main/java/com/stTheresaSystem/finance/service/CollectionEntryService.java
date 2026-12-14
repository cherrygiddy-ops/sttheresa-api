package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.CollectionEntry;
import com.stTheresaSystem.finance.repository.CollectionEntryRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class CollectionEntryService extends AbstractCrudService<CollectionEntry> {

    public CollectionEntryService(CollectionEntryRepository repository) {
        super(repository);
    }
}
