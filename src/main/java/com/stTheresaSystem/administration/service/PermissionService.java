package com.stTheresaSystem.administration.service;

import com.stTheresaSystem.administration.entity.Permission;
import com.stTheresaSystem.administration.repository.PermissionRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class PermissionService extends AbstractCrudService<Permission> {

    public PermissionService(PermissionRepository repository) {
        super(repository);
    }
}
