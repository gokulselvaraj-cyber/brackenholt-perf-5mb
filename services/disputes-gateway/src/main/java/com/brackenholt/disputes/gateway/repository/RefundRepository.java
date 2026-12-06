package com.brackenholt.disputes.gateway.repository;

import com.brackenholt.disputes.gateway.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByReference(String reference);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByChannel(String channel);
    List<Refund> findByDueDate(LocalDate dueDate);
    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByRiskBand(String riskBand);
    List<Refund> findByRegion(String region);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByExternalId(String externalId);
    List<Refund> findByExpiryDate(LocalDate expiryDate);
    List<Refund> findByAccountId(String accountId);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
    List<Refund> findByNote(String note);
}
