package com.brackenholt.fx.portal2.repository;

import com.brackenholt.fx.portal2.domain.FxQuote;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxQuoteRepository {

    Optional<FxQuote> findById(String id);

    FxQuote save(FxQuote value);

    List<FxQuote> findByApprovedBy(String approvedBy);
    List<FxQuote> findByReference(String reference);
    List<FxQuote> findByRiskBand(String riskBand);
    List<FxQuote> findByAccountId(String accountId);
    List<FxQuote> findByChannel(String channel);
    List<FxQuote> findByRegion(String region);
    List<FxQuote> findByExternalId(String externalId);
    List<FxQuote> findByCurrency(String currency);
    List<FxQuote> findByBranchCode(String branchCode);
    List<FxQuote> findByDueDate(LocalDate dueDate);
    List<FxQuote> findByCustomerId(String customerId);
    List<FxQuote> findByEffectiveDate(LocalDate effectiveDate);
    List<FxQuote> findByProductCode(String productCode);
}
