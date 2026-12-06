package com.brackenholt.payroll.store.repository;

import com.brackenholt.payroll.store.domain.Employer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployerRepository {

    Optional<Employer> findById(String id);

    Employer save(Employer value);

    List<Employer> findByReference(String reference);
    List<Employer> findByApprovedBy(String approvedBy);
    List<Employer> findByExternalId(String externalId);
    List<Employer> findByEffectiveDate(LocalDate effectiveDate);
    List<Employer> findByExpiryDate(LocalDate expiryDate);
    List<Employer> findByRegion(String region);
    List<Employer> findByAccountId(String accountId);
    List<Employer> findByReasonCode(String reasonCode);
    List<Employer> findByRiskBand(String riskBand);
    List<Employer> findByCustomerId(String customerId);
}
