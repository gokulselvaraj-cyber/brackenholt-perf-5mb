package com.brackenholt.lending.store.repository;

import com.brackenholt.lending.store.domain.LoanApplication;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LoanApplicationRepository {

    Optional<LoanApplication> findById(String id);

    LoanApplication save(LoanApplication value);

    List<LoanApplication> findByReference(String reference);
    List<LoanApplication> findByChannel(String channel);
    List<LoanApplication> findByCurrency(String currency);
    List<LoanApplication> findByNote(String note);
    List<LoanApplication> findByRegion(String region);
    List<LoanApplication> findByEffectiveDate(LocalDate effectiveDate);
    List<LoanApplication> findByCustomerId(String customerId);
    List<LoanApplication> findByAccountId(String accountId);
    List<LoanApplication> findByExpiryDate(LocalDate expiryDate);
    List<LoanApplication> findByReasonCode(String reasonCode);
    List<LoanApplication> findByExternalId(String externalId);
    List<LoanApplication> findByDueDate(LocalDate dueDate);
    List<LoanApplication> findByApprovedBy(String approvedBy);
}
