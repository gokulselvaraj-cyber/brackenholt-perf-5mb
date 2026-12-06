package com.brackenholt.lending.store.repository;

import com.brackenholt.lending.store.domain.Collateral;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CollateralRepository {

    Optional<Collateral> findById(String id);

    Collateral save(Collateral value);

    List<Collateral> findByChannel(String channel);
    List<Collateral> findByBranchCode(String branchCode);
    List<Collateral> findByExpiryDate(LocalDate expiryDate);
    List<Collateral> findByAccountId(String accountId);
    List<Collateral> findByProductCode(String productCode);
    List<Collateral> findByApprovedBy(String approvedBy);
    List<Collateral> findByNote(String note);
    List<Collateral> findByCurrency(String currency);
    List<Collateral> findByDueDate(LocalDate dueDate);
    List<Collateral> findByRiskBand(String riskBand);
    List<Collateral> findByExternalId(String externalId);
    List<Collateral> findByRegion(String region);
}
