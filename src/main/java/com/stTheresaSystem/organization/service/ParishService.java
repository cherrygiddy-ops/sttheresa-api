package com.stTheresaSystem.organization.service;

import com.stTheresaSystem.organization.entity.Parish;
import com.stTheresaSystem.organization.repository.ParishRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class ParishService extends AbstractCrudService<Parish> {

    public ParishService(ParishRepository repository) {
        super(repository);
    }
}
