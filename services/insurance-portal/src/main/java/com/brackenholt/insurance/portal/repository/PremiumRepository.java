package com.brackenholt.insurance.portal.repository;

import com.brackenholt.insurance.portal.domain.Premium;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PremiumRepository {

    Optional<Premium> findById(String id);

    Premium save(Premium value);

    List<Premium> findByAccountId(String accountId);
    List<Premium> findByDueDate(LocalDate dueDate);
    List<Premium> findByApprovedBy(String approvedBy);
    List<Premium> findByCustomerId(String customerId);
    List<Premium> findByRiskBand(String riskBand);
    List<Premium> findByCurrency(String currency);
    List<Premium> findByBranchCode(String branchCode);
    List<Premium> findByReasonCode(String reasonCode);
    List<Premium> findByEffectiveDate(LocalDate effectiveDate);
    List<Premium> findByReference(String reference);
    List<Premium> findByRegion(String region);
    List<Premium> findByStatus(String status);
}
