package com.brackenholt.reconciliation.api.repository;

import com.brackenholt.reconciliation.api.domain.ReconBreak;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReconBreakRepository {

    Optional<ReconBreak> findById(String id);

    ReconBreak save(ReconBreak value);

    List<ReconBreak> findByReference(String reference);
    List<ReconBreak> findByExternalId(String externalId);
    List<ReconBreak> findByAccountId(String accountId);
    List<ReconBreak> findByExpiryDate(LocalDate expiryDate);
    List<ReconBreak> findByCustomerId(String customerId);
    List<ReconBreak> findByCurrency(String currency);
    List<ReconBreak> findByEffectiveDate(LocalDate effectiveDate);
    List<ReconBreak> findByReasonCode(String reasonCode);
    List<ReconBreak> findByChannel(String channel);
    List<ReconBreak> findByBranchCode(String branchCode);
    List<ReconBreak> findByRegion(String region);
    List<ReconBreak> findByRiskBand(String riskBand);
}
