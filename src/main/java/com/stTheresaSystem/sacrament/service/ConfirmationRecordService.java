package com.stTheresaSystem.sacrament.service;

import com.stTheresaSystem.sacrament.entity.ConfirmationRecord;
import com.stTheresaSystem.sacrament.repository.ConfirmationRecordRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class ConfirmationRecordService extends AbstractCrudService<ConfirmationRecord> {

    public ConfirmationRecordService(ConfirmationRecordRepository repository) {
        super(repository);
    }
}
