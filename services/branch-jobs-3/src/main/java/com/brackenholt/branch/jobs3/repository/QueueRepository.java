package com.brackenholt.branch.jobs3.repository;

import com.brackenholt.branch.jobs3.domain.Queue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QueueRepository {

    Optional<Queue> findById(String id);

    Queue save(Queue value);

    List<Queue> findByReasonCode(String reasonCode);
    List<Queue> findByDueDate(LocalDate dueDate);
    List<Queue> findByApprovedBy(String approvedBy);
    List<Queue> findByReference(String reference);
    List<Queue> findByRiskBand(String riskBand);
    List<Queue> findByCustomerId(String customerId);
    List<Queue> findByStatus(String status);
    List<Queue> findByCurrency(String currency);
    List<Queue> findByExpiryDate(LocalDate expiryDate);
    List<Queue> findByProductCode(String productCode);
    List<Queue> findByNote(String note);
    List<Queue> findByBranchCode(String branchCode);
}
