package com.stTheresaSystem.finance.controller;

import com.stTheresaSystem.finance.dto.MemberFinancialRecordRequest;
import com.stTheresaSystem.finance.dto.MemberFinancialRecordResponse;
import com.stTheresaSystem.finance.entity.MemberFinancialRecord;
import com.stTheresaSystem.finance.mapper.MemberFinancialRecordMapper;
import com.stTheresaSystem.finance.service.MemberFinancialRecordService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/finance/member-records")
public class MemberFinancialRecordController {

    private final MemberFinancialRecordService service;

    public MemberFinancialRecordController(MemberFinancialRecordService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberFinancialRecordResponse create(
            @Valid @RequestBody MemberFinancialRecordRequest request
    ) {
        return MemberFinancialRecordMapper.toResponse(service.create(request));
    }

    @GetMapping
    public List<MemberFinancialRecordResponse> getAll() {
        return service.findAll()
                .stream()
                .map(MemberFinancialRecordMapper::toResponse)
                .toList();
    }

    @GetMapping("/member/{memberId}")
    public List<MemberFinancialRecordResponse> getByMember(
            @PathVariable UUID memberId
    ) {
        return service.findByMember(memberId)
                .stream()
                .map(MemberFinancialRecordMapper::toResponse)
                .toList();
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
