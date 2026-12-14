package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.ParishCollection;
import com.stTheresaSystem.finance.repository.ParishCollectionRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class ParishCollectionService extends AbstractCrudService<ParishCollection> {

    public ParishCollectionService(ParishCollectionRepository repository) {
        super(repository);
    }
}
