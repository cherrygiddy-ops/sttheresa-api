package com.stTheresaSystem.sacrament.service;

import com.stTheresaSystem.sacrament.entity.FirstCommunionRecord;
import com.stTheresaSystem.sacrament.repository.FirstCommunionRecordRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class FirstCommunionRecordService extends AbstractCrudService<FirstCommunionRecord> {

    public FirstCommunionRecordService(FirstCommunionRecordRepository repository) {
        super(repository);
    }
}
