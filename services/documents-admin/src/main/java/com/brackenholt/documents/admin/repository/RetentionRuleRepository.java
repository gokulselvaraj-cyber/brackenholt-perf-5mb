package com.brackenholt.documents.admin.repository;

import com.brackenholt.documents.admin.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByCustomerId(String customerId);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByNote(String note);
}
