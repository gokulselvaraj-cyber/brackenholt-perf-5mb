package com.brackenholt.branch.api.repository;

import com.brackenholt.branch.api.domain.CashDrawer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashDrawerRepository {

    Optional<CashDrawer> findById(String id);

    CashDrawer save(CashDrawer value);

    List<CashDrawer> findByApprovedBy(String approvedBy);
    List<CashDrawer> findByProductCode(String productCode);
    List<CashDrawer> findByNote(String note);
    List<CashDrawer> findByReference(String reference);
    List<CashDrawer> findByEffectiveDate(LocalDate effectiveDate);
    List<CashDrawer> findByBranchCode(String branchCode);
    List<CashDrawer> findByStatus(String status);
    List<CashDrawer> findByAccountId(String accountId);
    List<CashDrawer> findByExternalId(String externalId);
    List<CashDrawer> findByDueDate(LocalDate dueDate);
    List<CashDrawer> findByExpiryDate(LocalDate expiryDate);
    List<CashDrawer> findByChannel(String channel);
}
