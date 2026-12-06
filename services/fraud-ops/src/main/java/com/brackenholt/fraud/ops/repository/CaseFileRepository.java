package com.brackenholt.fraud.ops.repository;

import com.brackenholt.fraud.ops.domain.CaseFile;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CaseFileRepository {

    Optional<CaseFile> findById(String id);

    CaseFile save(CaseFile value);

    List<CaseFile> findByApprovedBy(String approvedBy);
    List<CaseFile> findByAccountId(String accountId);
    List<CaseFile> findByReference(String reference);
    List<CaseFile> findByDueDate(LocalDate dueDate);
    List<CaseFile> findByStatus(String status);
    List<CaseFile> findByCustomerId(String customerId);
    List<CaseFile> findByReasonCode(String reasonCode);
    List<CaseFile> findByChannel(String channel);
    List<CaseFile> findByCurrency(String currency);
    List<CaseFile> findByRiskBand(String riskBand);
    List<CaseFile> findByExpiryDate(LocalDate expiryDate);
    List<CaseFile> findByProductCode(String productCode);
    List<CaseFile> findByEffectiveDate(LocalDate effectiveDate);
}
