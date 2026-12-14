package com.stTheresaSystem.administration.service;

import com.stTheresaSystem.administration.entity.AuditLog;
import com.stTheresaSystem.administration.repository.AuditLogRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class AuditLogService extends AbstractCrudService<AuditLog> {

    public AuditLogService(AuditLogRepository repository) {
        super(repository);
    }
}
