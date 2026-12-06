package com.brackenholt.disputes.rules.repository;

import com.brackenholt.disputes.rules.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByReference(String reference);
    List<Refund> findByDueDate(LocalDate dueDate);
    List<Refund> findByChannel(String channel);
    List<Refund> findByRegion(String region);
    List<Refund> findByNote(String note);
    List<Refund> findByRiskBand(String riskBand);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByExternalId(String externalId);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByBranchCode(String branchCode);
}
