package com.brackenholt.branch.jobs2.repository;

import com.brackenholt.branch.jobs2.domain.Queue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QueueRepository {

    Optional<Queue> findById(String id);

    Queue save(Queue value);

    List<Queue> findByBranchCode(String branchCode);
    List<Queue> findByExternalId(String externalId);
    List<Queue> findByProductCode(String productCode);
    List<Queue> findByReference(String reference);
    List<Queue> findByDueDate(LocalDate dueDate);
    List<Queue> findByApprovedBy(String approvedBy);
    List<Queue> findByEffectiveDate(LocalDate effectiveDate);
    List<Queue> findByAccountId(String accountId);
    List<Queue> findByRegion(String region);
    List<Queue> findByStatus(String status);
    List<Queue> findByReasonCode(String reasonCode);
    List<Queue> findByExpiryDate(LocalDate expiryDate);
    List<Queue> findByNote(String note);
}
