package com.brackenholt.insurance.portal.repository;

import com.brackenholt.insurance.portal.domain.Policy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PolicyRepository {

    Optional<Policy> findById(String id);

    Policy save(Policy value);

    List<Policy> findByChannel(String channel);
    List<Policy> findByRegion(String region);
    List<Policy> findByExpiryDate(LocalDate expiryDate);
    List<Policy> findByCurrency(String currency);
    List<Policy> findByProductCode(String productCode);
    List<Policy> findByRiskBand(String riskBand);
    List<Policy> findByReference(String reference);
    List<Policy> findByDueDate(LocalDate dueDate);
    List<Policy> findByReasonCode(String reasonCode);
    List<Policy> findByCustomerId(String customerId);
    List<Policy> findByNote(String note);
    List<Policy> findByExternalId(String externalId);
}
