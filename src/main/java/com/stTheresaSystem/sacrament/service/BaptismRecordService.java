package com.stTheresaSystem.sacrament.service;

import com.stTheresaSystem.sacrament.entity.BaptismRecord;
import com.stTheresaSystem.sacrament.repository.BaptismRecordRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class BaptismRecordService extends AbstractCrudService<BaptismRecord> {

    public BaptismRecordService(BaptismRecordRepository repository) {
        super(repository);
    }
}
