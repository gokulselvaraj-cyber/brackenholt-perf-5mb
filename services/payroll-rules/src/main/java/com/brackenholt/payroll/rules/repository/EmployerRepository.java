package com.brackenholt.payroll.rules.repository;

import com.brackenholt.payroll.rules.domain.Employer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployerRepository {

    Optional<Employer> findById(String id);

    Employer save(Employer value);

    List<Employer> findByNote(String note);
    List<Employer> findByAccountId(String accountId);
    List<Employer> findByStatus(String status);
    List<Employer> findByProductCode(String productCode);
    List<Employer> findByCustomerId(String customerId);
    List<Employer> findByBranchCode(String branchCode);
    List<Employer> findByEffectiveDate(LocalDate effectiveDate);
    List<Employer> findByReasonCode(String reasonCode);
    List<Employer> findByExpiryDate(LocalDate expiryDate);
    List<Employer> findByRiskBand(String riskBand);
    List<Employer> findByReference(String reference);
}
