package com.brackenholt.savings.insights.repository;

import com.brackenholt.savings.insights.domain.Deposit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DepositRepository {

    Optional<Deposit> findById(String id);

    Deposit save(Deposit value);

    List<Deposit> findByChannel(String channel);
    List<Deposit> findByAccountId(String accountId);
    List<Deposit> findByEffectiveDate(LocalDate effectiveDate);
    List<Deposit> findByExternalId(String externalId);
    List<Deposit> findByReference(String reference);
    List<Deposit> findByNote(String note);
    List<Deposit> findByRiskBand(String riskBand);
    List<Deposit> findByExpiryDate(LocalDate expiryDate);
    List<Deposit> findByStatus(String status);
    List<Deposit> findByBranchCode(String branchCode);
    List<Deposit> findByDueDate(LocalDate dueDate);
    List<Deposit> findByReasonCode(String reasonCode);
    List<Deposit> findByCustomerId(String customerId);
    List<Deposit> findByCurrency(String currency);
}
