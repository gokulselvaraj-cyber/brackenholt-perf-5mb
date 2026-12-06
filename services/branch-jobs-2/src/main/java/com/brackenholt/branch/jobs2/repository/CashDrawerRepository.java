package com.brackenholt.branch.jobs2.repository;

import com.brackenholt.branch.jobs2.domain.CashDrawer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashDrawerRepository {

    Optional<CashDrawer> findById(String id);

    CashDrawer save(CashDrawer value);

    List<CashDrawer> findByDueDate(LocalDate dueDate);
    List<CashDrawer> findByReasonCode(String reasonCode);
    List<CashDrawer> findByProductCode(String productCode);
    List<CashDrawer> findByNote(String note);
    List<CashDrawer> findByReference(String reference);
    List<CashDrawer> findByExternalId(String externalId);
    List<CashDrawer> findByApprovedBy(String approvedBy);
    List<CashDrawer> findByRiskBand(String riskBand);
    List<CashDrawer> findByBranchCode(String branchCode);
    List<CashDrawer> findByExpiryDate(LocalDate expiryDate);
    List<CashDrawer> findByEffectiveDate(LocalDate effectiveDate);
    List<CashDrawer> findByStatus(String status);
}
