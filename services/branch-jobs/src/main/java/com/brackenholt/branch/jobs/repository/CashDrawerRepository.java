package com.brackenholt.branch.jobs.repository;

import com.brackenholt.branch.jobs.domain.CashDrawer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashDrawerRepository {

    Optional<CashDrawer> findById(String id);

    CashDrawer save(CashDrawer value);

    List<CashDrawer> findByExternalId(String externalId);
    List<CashDrawer> findByRegion(String region);
    List<CashDrawer> findByExpiryDate(LocalDate expiryDate);
    List<CashDrawer> findByStatus(String status);
    List<CashDrawer> findByBranchCode(String branchCode);
    List<CashDrawer> findByCustomerId(String customerId);
    List<CashDrawer> findByAccountId(String accountId);
    List<CashDrawer> findByProductCode(String productCode);
    List<CashDrawer> findByEffectiveDate(LocalDate effectiveDate);
    List<CashDrawer> findByRiskBand(String riskBand);
    List<CashDrawer> findByReference(String reference);
}
