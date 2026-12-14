package com.stTheresaSystem.administration.service;

import com.stTheresaSystem.administration.entity.Role;
import com.stTheresaSystem.administration.repository.RoleRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class RoleService extends AbstractCrudService<Role> {

    public RoleService(RoleRepository repository) {
        super(repository);
    }
}
