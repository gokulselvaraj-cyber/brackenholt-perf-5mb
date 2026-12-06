package com.brackenholt.branch.api.repository;

import com.brackenholt.branch.api.domain.Queue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QueueRepository {

    Optional<Queue> findById(String id);

    Queue save(Queue value);

    List<Queue> findByReference(String reference);
    List<Queue> findByRiskBand(String riskBand);
    List<Queue> findByRegion(String region);
    List<Queue> findByStatus(String status);
    List<Queue> findByEffectiveDate(LocalDate effectiveDate);
    List<Queue> findByCurrency(String currency);
    List<Queue> findByApprovedBy(String approvedBy);
    List<Queue> findByDueDate(LocalDate dueDate);
    List<Queue> findByAccountId(String accountId);
    List<Queue> findByBranchCode(String branchCode);
    List<Queue> findByExpiryDate(LocalDate expiryDate);
    List<Queue> findByExternalId(String externalId);
}
