package com.brackenholt.disputes.events.repository;

import com.brackenholt.disputes.events.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByRegion(String region);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByChannel(String channel);
    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByReference(String reference);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByRiskBand(String riskBand);
    List<Refund> findByStatus(String status);
}
