package com.brackenholt.mortgages.admin.repository;

import com.brackenholt.mortgages.admin.domain.MortgageCase;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MortgageCaseRepository {

    Optional<MortgageCase> findById(String id);

    MortgageCase save(MortgageCase value);

    List<MortgageCase> findByNote(String note);
    List<MortgageCase> findByExpiryDate(LocalDate expiryDate);
    List<MortgageCase> findByCurrency(String currency);
    List<MortgageCase> findByEffectiveDate(LocalDate effectiveDate);
    List<MortgageCase> findByDueDate(LocalDate dueDate);
    List<MortgageCase> findByStatus(String status);
    List<MortgageCase> findByAccountId(String accountId);
    List<MortgageCase> findByChannel(String channel);
    List<MortgageCase> findByBranchCode(String branchCode);
    List<MortgageCase> findByReasonCode(String reasonCode);
    List<MortgageCase> findByRegion(String region);
    List<MortgageCase> findByApprovedBy(String approvedBy);
    List<MortgageCase> findByProductCode(String productCode);
}
