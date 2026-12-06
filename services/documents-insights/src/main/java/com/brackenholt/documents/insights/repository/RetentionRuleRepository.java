package com.brackenholt.documents.insights.repository;

import com.brackenholt.documents.insights.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByCustomerId(String customerId);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByRegion(String region);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByNote(String note);
}
