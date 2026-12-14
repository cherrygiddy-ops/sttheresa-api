package com.stTheresaSystem.administration.service;

import com.stTheresaSystem.administration.entity.RolePermission;
import com.stTheresaSystem.administration.repository.RolePermissionRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class RolePermissionService extends AbstractCrudService<RolePermission> {

    public RolePermissionService(RolePermissionRepository repository) {
        super(repository);
    }
}
