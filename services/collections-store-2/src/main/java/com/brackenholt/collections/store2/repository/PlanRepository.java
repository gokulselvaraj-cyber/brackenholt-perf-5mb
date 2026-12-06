package com.brackenholt.collections.store2.repository;

import com.brackenholt.collections.store2.domain.Plan;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlanRepository {

    Optional<Plan> findById(String id);

    Plan save(Plan value);

    List<Plan> findByApprovedBy(String approvedBy);
    List<Plan> findByBranchCode(String branchCode);
    List<Plan> findByRegion(String region);
    List<Plan> findByAccountId(String accountId);
    List<Plan> findByCurrency(String currency);
    List<Plan> findByChannel(String channel);
    List<Plan> findByDueDate(LocalDate dueDate);
    List<Plan> findByCustomerId(String customerId);
    List<Plan> findByStatus(String status);
    List<Plan> findByRiskBand(String riskBand);
    List<Plan> findByReference(String reference);
    List<Plan> findByNote(String note);
    List<Plan> findByReasonCode(String reasonCode);
}
