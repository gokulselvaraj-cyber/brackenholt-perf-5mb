package com.brackenholt.reconciliation.jobs.repository;

import com.brackenholt.reconciliation.jobs.domain.ReconBreak;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReconBreakRepository {

    Optional<ReconBreak> findById(String id);

    ReconBreak save(ReconBreak value);

    List<ReconBreak> findByChannel(String channel);
    List<ReconBreak> findByExpiryDate(LocalDate expiryDate);
    List<ReconBreak> findByBranchCode(String branchCode);
    List<ReconBreak> findByAccountId(String accountId);
    List<ReconBreak> findByReference(String reference);
    List<ReconBreak> findByDueDate(LocalDate dueDate);
    List<ReconBreak> findByReasonCode(String reasonCode);
    List<ReconBreak> findByProductCode(String productCode);
    List<ReconBreak> findByCustomerId(String customerId);
    List<ReconBreak> findByRiskBand(String riskBand);
    List<ReconBreak> findByEffectiveDate(LocalDate effectiveDate);
    List<ReconBreak> findByExternalId(String externalId);
}
