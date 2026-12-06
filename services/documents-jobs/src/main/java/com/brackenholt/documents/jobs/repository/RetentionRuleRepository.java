package com.brackenholt.documents.jobs.repository;

import com.brackenholt.documents.jobs.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByRegion(String region);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByCustomerId(String customerId);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByChannel(String channel);
}
