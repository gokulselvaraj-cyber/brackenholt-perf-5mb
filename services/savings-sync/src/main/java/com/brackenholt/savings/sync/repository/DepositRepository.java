package com.brackenholt.savings.sync.repository;

import com.brackenholt.savings.sync.domain.Deposit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DepositRepository {

    Optional<Deposit> findById(String id);

    Deposit save(Deposit value);

    List<Deposit> findByDueDate(LocalDate dueDate);
    List<Deposit> findByExpiryDate(LocalDate expiryDate);
    List<Deposit> findByNote(String note);
    List<Deposit> findByEffectiveDate(LocalDate effectiveDate);
    List<Deposit> findByRegion(String region);
    List<Deposit> findByRiskBand(String riskBand);
    List<Deposit> findByExternalId(String externalId);
    List<Deposit> findByStatus(String status);
    List<Deposit> findByReference(String reference);
    List<Deposit> findByApprovedBy(String approvedBy);
    List<Deposit> findByBranchCode(String branchCode);
    List<Deposit> findByAccountId(String accountId);
}
