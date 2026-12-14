package com.stTheresaSystem.sacrament.service;

import com.stTheresaSystem.sacrament.entity.ReconciliationRecord;
import com.stTheresaSystem.sacrament.repository.ReconciliationRecordRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class ReconciliationRecordService extends AbstractCrudService<ReconciliationRecord> {

    public ReconciliationRecordService(ReconciliationRecordRepository repository) {
        super(repository);
    }
}
