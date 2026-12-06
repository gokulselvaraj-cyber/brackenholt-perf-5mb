package com.brackenholt.insurance.adapter.repository;

import com.brackenholt.insurance.adapter.domain.Policy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PolicyRepository {

    Optional<Policy> findById(String id);

    Policy save(Policy value);

    List<Policy> findByReasonCode(String reasonCode);
    List<Policy> findByRiskBand(String riskBand);
    List<Policy> findByRegion(String region);
    List<Policy> findByDueDate(LocalDate dueDate);
    List<Policy> findByStatus(String status);
    List<Policy> findByExpiryDate(LocalDate expiryDate);
    List<Policy> findByChannel(String channel);
    List<Policy> findByNote(String note);
    List<Policy> findByReference(String reference);
    List<Policy> findByProductCode(String productCode);
    List<Policy> findByExternalId(String externalId);
    List<Policy> findByCurrency(String currency);
}
