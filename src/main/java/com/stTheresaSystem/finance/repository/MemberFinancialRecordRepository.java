package com.stTheresaSystem.finance.repository;

import com.stTheresaSystem.finance.entity.ContributionType;
import com.stTheresaSystem.finance.entity.MemberFinancialRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface MemberFinancialRecordRepository
        extends JpaRepository<MemberFinancialRecord, UUID> {

    @Query("""
        SELECT r FROM MemberFinancialRecord r
        JOIN FETCH r.member
        ORDER BY r.paymentDate DESC
    """)
    List<MemberFinancialRecord> findAllWithMember();

    @Query("""
        SELECT r FROM MemberFinancialRecord r
        JOIN FETCH r.member
        WHERE r.member.id = :memberId
        ORDER BY r.paymentDate DESC
    """)
    List<MemberFinancialRecord> findByMemberWithDetails(
            @Param("memberId") UUID memberId
    );

    List<MemberFinancialRecord> findByContributionTypeOrderByPaymentDateDesc(
            ContributionType contributionType
    );
}