package com.brackenholt.payroll.rules.repository;

import com.brackenholt.payroll.rules.domain.Deduction;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DeductionRepository {

    Optional<Deduction> findById(String id);

    Deduction save(Deduction value);

    List<Deduction> findByApprovedBy(String approvedBy);
    List<Deduction> findByBranchCode(String branchCode);
    List<Deduction> findByChannel(String channel);
    List<Deduction> findByAccountId(String accountId);
    List<Deduction> findByExpiryDate(LocalDate expiryDate);
    List<Deduction> findByDueDate(LocalDate dueDate);
    List<Deduction> findByNote(String note);
    List<Deduction> findByCustomerId(String customerId);
    List<Deduction> findByRegion(String region);
    List<Deduction> findByCurrency(String currency);
    List<Deduction> findByReasonCode(String reasonCode);
    List<Deduction> findByEffectiveDate(LocalDate effectiveDate);
}
