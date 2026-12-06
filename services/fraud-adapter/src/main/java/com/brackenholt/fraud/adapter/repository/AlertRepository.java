package com.brackenholt.fraud.adapter.repository;

import com.brackenholt.fraud.adapter.domain.Alert;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AlertRepository {

    Optional<Alert> findById(String id);

    Alert save(Alert value);

    List<Alert> findByApprovedBy(String approvedBy);
    List<Alert> findByExternalId(String externalId);
    List<Alert> findByEffectiveDate(LocalDate effectiveDate);
    List<Alert> findByChannel(String channel);
    List<Alert> findByBranchCode(String branchCode);
    List<Alert> findByAccountId(String accountId);
    List<Alert> findByExpiryDate(LocalDate expiryDate);
    List<Alert> findByCurrency(String currency);
    List<Alert> findByNote(String note);
    List<Alert> findByReasonCode(String reasonCode);
    List<Alert> findByCustomerId(String customerId);
    List<Alert> findByDueDate(LocalDate dueDate);
}
