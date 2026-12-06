package com.brackenholt.fraud.ops.repository;

import com.brackenholt.fraud.ops.domain.Alert;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AlertRepository {

    Optional<Alert> findById(String id);

    Alert save(Alert value);

    List<Alert> findByCurrency(String currency);
    List<Alert> findByRegion(String region);
    List<Alert> findByStatus(String status);
    List<Alert> findByReasonCode(String reasonCode);
    List<Alert> findByAccountId(String accountId);
    List<Alert> findByEffectiveDate(LocalDate effectiveDate);
    List<Alert> findByExternalId(String externalId);
    List<Alert> findByCustomerId(String customerId);
    List<Alert> findByChannel(String channel);
    List<Alert> findByExpiryDate(LocalDate expiryDate);
    List<Alert> findByRiskBand(String riskBand);
    List<Alert> findByProductCode(String productCode);
}
