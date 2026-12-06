package com.brackenholt.fx.worker5.repository;

import com.brackenholt.fx.worker5.domain.FxTrade;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxTradeRepository {

    Optional<FxTrade> findById(String id);

    FxTrade save(FxTrade value);

    List<FxTrade> findByRiskBand(String riskBand);
    List<FxTrade> findByStatus(String status);
    List<FxTrade> findByNote(String note);
    List<FxTrade> findByExternalId(String externalId);
    List<FxTrade> findByBranchCode(String branchCode);
    List<FxTrade> findByCustomerId(String customerId);
    List<FxTrade> findByApprovedBy(String approvedBy);
    List<FxTrade> findByReference(String reference);
    List<FxTrade> findByAccountId(String accountId);
    List<FxTrade> findByEffectiveDate(LocalDate effectiveDate);
    List<FxTrade> findByCurrency(String currency);
    List<FxTrade> findByExpiryDate(LocalDate expiryDate);
    List<FxTrade> findByDueDate(LocalDate dueDate);
}
