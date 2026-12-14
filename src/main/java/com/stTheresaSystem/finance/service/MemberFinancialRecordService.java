package com.stTheresaSystem.finance.service;

import com.stTheresaSystem.finance.dto.MemberFinancialRecordRequest;
import com.stTheresaSystem.finance.entity.MemberFinancialRecord;
import com.stTheresaSystem.finance.mapper.MemberFinancialRecordMapper;
import com.stTheresaSystem.finance.repository.MemberFinancialRecordRepository;
import com.stTheresaSystem.membership.entity.Member;
import com.stTheresaSystem.membership.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class MemberFinancialRecordService {

    private final MemberFinancialRecordRepository recordRepository;
    private final MemberRepository memberRepository;

    public MemberFinancialRecordService(
            MemberFinancialRecordRepository recordRepository,
            MemberRepository memberRepository
    ) {
        this.recordRepository = recordRepository;
        this.memberRepository = memberRepository;
    }

    @Transactional
    public MemberFinancialRecord create(MemberFinancialRecordRequest request) {
        Member member = memberRepository.findById(request.memberId())
                .orElseThrow(() -> new IllegalArgumentException("Member not found."));

        MemberFinancialRecord record =
                MemberFinancialRecordMapper.toEntity(request, member);

        return recordRepository.save(record);
    }

    @Transactional(readOnly = true)
    public List<MemberFinancialRecord> findAll() {
        return recordRepository.findAllWithMember();
    }

    @Transactional(readOnly = true)
    public List<MemberFinancialRecord> findByMember(UUID memberId) {
        if (!memberRepository.existsById(memberId)) {
            throw new IllegalArgumentException("Member not found.");
        }

        return recordRepository.findByMemberWithDetails(memberId);
    }
    @Transactional
    public void delete(UUID id) {
        if (!recordRepository.existsById(id)) {
            throw new IllegalArgumentException("Contribution record not found.");
        }

        recordRepository.deleteById(id);
    }
}
