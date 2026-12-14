package com.stTheresaSystem.membership.service;

import com.stTheresaSystem.membership.entity.Family;
import com.stTheresaSystem.membership.repository.FamilyRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class FamilyService extends AbstractCrudService<Family> {

    public FamilyService(FamilyRepository repository) {
        super(repository);
    }
}
