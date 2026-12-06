package com.brackenholt.payroll.store.repository;

import com.brackenholt.payroll.store.domain.Deduction;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DeductionRepository {

    Optional<Deduction> findById(String id);

    Deduction save(Deduction value);

    List<Deduction> findByRiskBand(String riskBand);
    List<Deduction> findByBranchCode(String branchCode);
    List<Deduction> findByExpiryDate(LocalDate expiryDate);
    List<Deduction> findByCurrency(String currency);
    List<Deduction> findByNote(String note);
    List<Deduction> findByStatus(String status);
    List<Deduction> findByReference(String reference);
    List<Deduction> findByRegion(String region);
    List<Deduction> findByAccountId(String accountId);
    List<Deduction> findByCustomerId(String customerId);
    List<Deduction> findByExternalId(String externalId);
    List<Deduction> findByReasonCode(String reasonCode);
}
