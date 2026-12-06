package com.brackenholt.documents.adapter.repository;

import com.brackenholt.documents.adapter.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByCustomerId(String customerId);
}
