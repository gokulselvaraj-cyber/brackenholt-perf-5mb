package com.brackenholt.documents.adapter2.repository;

import com.brackenholt.documents.adapter2.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByNote(String note);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByRegion(String region);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
}
