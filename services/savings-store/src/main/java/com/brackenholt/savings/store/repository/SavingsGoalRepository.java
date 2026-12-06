package com.brackenholt.savings.store.repository;

import com.brackenholt.savings.store.domain.SavingsGoal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SavingsGoalRepository {

    Optional<SavingsGoal> findById(String id);

    SavingsGoal save(SavingsGoal value);

    List<SavingsGoal> findByReasonCode(String reasonCode);
    List<SavingsGoal> findByAccountId(String accountId);
    List<SavingsGoal> findByCurrency(String currency);
    List<SavingsGoal> findByRegion(String region);
    List<SavingsGoal> findByCustomerId(String customerId);
    List<SavingsGoal> findByStatus(String status);
    List<SavingsGoal> findByExternalId(String externalId);
    List<SavingsGoal> findByEffectiveDate(LocalDate effectiveDate);
    List<SavingsGoal> findByApprovedBy(String approvedBy);
    List<SavingsGoal> findByBranchCode(String branchCode);
    List<SavingsGoal> findByNote(String note);
    List<SavingsGoal> findByReference(String reference);
    List<SavingsGoal> findByProductCode(String productCode);
    List<SavingsGoal> findByDueDate(LocalDate dueDate);
}
