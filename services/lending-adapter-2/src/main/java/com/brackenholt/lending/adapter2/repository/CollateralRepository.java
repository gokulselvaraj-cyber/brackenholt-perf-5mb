package com.brackenholt.lending.adapter2.repository;

import com.brackenholt.lending.adapter2.domain.Collateral;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CollateralRepository {

    Optional<Collateral> findById(String id);

    Collateral save(Collateral value);

    List<Collateral> findByDueDate(LocalDate dueDate);
    List<Collateral> findByProductCode(String productCode);
    List<Collateral> findByApprovedBy(String approvedBy);
    List<Collateral> findByStatus(String status);
    List<Collateral> findByBranchCode(String branchCode);
    List<Collateral> findByCustomerId(String customerId);
    List<Collateral> findByNote(String note);
    List<Collateral> findByExpiryDate(LocalDate expiryDate);
    List<Collateral> findByRiskBand(String riskBand);
    List<Collateral> findByReference(String reference);
}
