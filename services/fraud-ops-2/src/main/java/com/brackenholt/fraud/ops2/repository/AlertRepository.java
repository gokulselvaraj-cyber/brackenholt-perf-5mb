package com.brackenholt.fraud.ops2.repository;

import com.brackenholt.fraud.ops2.domain.Alert;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AlertRepository {

    Optional<Alert> findById(String id);

    Alert save(Alert value);

    List<Alert> findByExternalId(String externalId);
    List<Alert> findByRiskBand(String riskBand);
    List<Alert> findByReference(String reference);
    List<Alert> findByBranchCode(String branchCode);
    List<Alert> findByReasonCode(String reasonCode);
    List<Alert> findByRegion(String region);
    List<Alert> findByStatus(String status);
    List<Alert> findByExpiryDate(LocalDate expiryDate);
    List<Alert> findByEffectiveDate(LocalDate effectiveDate);
    List<Alert> findByChannel(String channel);
    List<Alert> findByProductCode(String productCode);
}
