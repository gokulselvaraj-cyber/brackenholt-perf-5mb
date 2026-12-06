package com.brackenholt.insurance.adapter.repository;

import com.brackenholt.insurance.adapter.domain.Premium;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PremiumRepository {

    Optional<Premium> findById(String id);

    Premium save(Premium value);

    List<Premium> findByReasonCode(String reasonCode);
    List<Premium> findByAccountId(String accountId);
    List<Premium> findByDueDate(LocalDate dueDate);
    List<Premium> findByCurrency(String currency);
    List<Premium> findByNote(String note);
    List<Premium> findByReference(String reference);
    List<Premium> findByProductCode(String productCode);
    List<Premium> findByRiskBand(String riskBand);
    List<Premium> findByExternalId(String externalId);
    List<Premium> findByCustomerId(String customerId);
    List<Premium> findByExpiryDate(LocalDate expiryDate);
    List<Premium> findByStatus(String status);
}
