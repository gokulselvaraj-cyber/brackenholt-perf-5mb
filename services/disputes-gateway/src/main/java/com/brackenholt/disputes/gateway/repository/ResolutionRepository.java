package com.brackenholt.disputes.gateway.repository;

import com.brackenholt.disputes.gateway.domain.Resolution;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ResolutionRepository {

    Optional<Resolution> findById(String id);

    Resolution save(Resolution value);

    List<Resolution> findByReference(String reference);
    List<Resolution> findByEffectiveDate(LocalDate effectiveDate);
    List<Resolution> findByNote(String note);
    List<Resolution> findByProductCode(String productCode);
    List<Resolution> findByDueDate(LocalDate dueDate);
    List<Resolution> findByCustomerId(String customerId);
    List<Resolution> findByExpiryDate(LocalDate expiryDate);
    List<Resolution> findByAccountId(String accountId);
    List<Resolution> findByExternalId(String externalId);
    List<Resolution> findByReasonCode(String reasonCode);
    List<Resolution> findByStatus(String status);
    List<Resolution> findByRiskBand(String riskBand);
    List<Resolution> findByBranchCode(String branchCode);
}
