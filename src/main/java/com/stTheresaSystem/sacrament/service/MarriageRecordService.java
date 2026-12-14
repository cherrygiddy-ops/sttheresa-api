package com.stTheresaSystem.sacrament.service;

import com.stTheresaSystem.sacrament.entity.MarriageRecord;
import com.stTheresaSystem.sacrament.repository.MarriageRecordRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class MarriageRecordService extends AbstractCrudService<MarriageRecord> {

    public MarriageRecordService(MarriageRecordRepository repository) {
        super(repository);
    }
}
