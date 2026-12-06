package com.brackenholt.savings.insights.repository;

import com.brackenholt.savings.insights.domain.Withdrawal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WithdrawalRepository {

    Optional<Withdrawal> findById(String id);

    Withdrawal save(Withdrawal value);

    List<Withdrawal> findByCurrency(String currency);
    List<Withdrawal> findByRegion(String region);
    List<Withdrawal> findByReasonCode(String reasonCode);
    List<Withdrawal> findByAccountId(String accountId);
    List<Withdrawal> findByNote(String note);
    List<Withdrawal> findByExpiryDate(LocalDate expiryDate);
    List<Withdrawal> findByProductCode(String productCode);
    List<Withdrawal> findByDueDate(LocalDate dueDate);
    List<Withdrawal> findByEffectiveDate(LocalDate effectiveDate);
    List<Withdrawal> findByApprovedBy(String approvedBy);
    List<Withdrawal> findByRiskBand(String riskBand);
    List<Withdrawal> findByExternalId(String externalId);
    List<Withdrawal> findByBranchCode(String branchCode);
}
