package com.brackenholt.collections.store2.repository;

import com.brackenholt.collections.store2.domain.WriteOff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WriteOffRepository {

    Optional<WriteOff> findById(String id);

    WriteOff save(WriteOff value);

    List<WriteOff> findByStatus(String status);
    List<WriteOff> findByExternalId(String externalId);
    List<WriteOff> findByChannel(String channel);
    List<WriteOff> findByReference(String reference);
    List<WriteOff> findByReasonCode(String reasonCode);
    List<WriteOff> findByApprovedBy(String approvedBy);
    List<WriteOff> findByCurrency(String currency);
    List<WriteOff> findByBranchCode(String branchCode);
    List<WriteOff> findByExpiryDate(LocalDate expiryDate);
    List<WriteOff> findByProductCode(String productCode);
    List<WriteOff> findByDueDate(LocalDate dueDate);
    List<WriteOff> findByRiskBand(String riskBand);
    List<WriteOff> findByEffectiveDate(LocalDate effectiveDate);
}
