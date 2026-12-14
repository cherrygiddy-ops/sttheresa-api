package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.entity.Receipt;
import com.stTheresaSystem.finance.repository.ReceiptRepository;
import com.stTheresaSystem.common.service.AbstractCrudService;
import org.springframework.stereotype.Service;

@Service
public class ReceiptService extends AbstractCrudService<Receipt> {

    public ReceiptService(ReceiptRepository repository) {
        super(repository);
    }
}
