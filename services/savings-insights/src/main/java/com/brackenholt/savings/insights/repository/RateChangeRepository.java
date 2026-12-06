package com.brackenholt.savings.insights.repository;

import com.brackenholt.savings.insights.domain.RateChange;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RateChangeRepository {

    Optional<RateChange> findById(String id);

    RateChange save(RateChange value);

    List<RateChange> findByCustomerId(String customerId);
    List<RateChange> findByAccountId(String accountId);
    List<RateChange> findByStatus(String status);
    List<RateChange> findByReasonCode(String reasonCode);
    List<RateChange> findByBranchCode(String branchCode);
    List<RateChange> findByCurrency(String currency);
    List<RateChange> findByEffectiveDate(LocalDate effectiveDate);
    List<RateChange> findByDueDate(LocalDate dueDate);
    List<RateChange> findByRiskBand(String riskBand);
    List<RateChange> findByExternalId(String externalId);
    List<RateChange> findByNote(String note);
    List<RateChange> findByExpiryDate(LocalDate expiryDate);
}
