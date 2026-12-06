package com.brackenholt.lending.worker.repository;

import com.brackenholt.lending.worker.domain.Drawdown;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DrawdownRepository {

    Optional<Drawdown> findById(String id);

    Drawdown save(Drawdown value);

    List<Drawdown> findByProductCode(String productCode);
    List<Drawdown> findByNote(String note);
    List<Drawdown> findByExpiryDate(LocalDate expiryDate);
    List<Drawdown> findByCustomerId(String customerId);
    List<Drawdown> findByCurrency(String currency);
    List<Drawdown> findByAccountId(String accountId);
    List<Drawdown> findByApprovedBy(String approvedBy);
    List<Drawdown> findByReasonCode(String reasonCode);
    List<Drawdown> findByRegion(String region);
    List<Drawdown> findByExternalId(String externalId);
    List<Drawdown> findByRiskBand(String riskBand);
    List<Drawdown> findByBranchCode(String branchCode);
    List<Drawdown> findByDueDate(LocalDate dueDate);
    List<Drawdown> findByStatus(String status);
}
