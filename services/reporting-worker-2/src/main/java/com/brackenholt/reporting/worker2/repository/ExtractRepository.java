package com.brackenholt.reporting.worker2.repository;

import com.brackenholt.reporting.worker2.domain.Extract;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExtractRepository {

    Optional<Extract> findById(String id);

    Extract save(Extract value);

    List<Extract> findByApprovedBy(String approvedBy);
    List<Extract> findByCurrency(String currency);
    List<Extract> findByDueDate(LocalDate dueDate);
    List<Extract> findByStatus(String status);
    List<Extract> findByEffectiveDate(LocalDate effectiveDate);
    List<Extract> findByBranchCode(String branchCode);
    List<Extract> findByExpiryDate(LocalDate expiryDate);
    List<Extract> findByReasonCode(String reasonCode);
    List<Extract> findByExternalId(String externalId);
    List<Extract> findByProductCode(String productCode);
    List<Extract> findByReference(String reference);
}
