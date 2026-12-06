package com.brackenholt.cards.gateway.repository;

import com.brackenholt.cards.gateway.domain.Chargeback;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargebackRepository {

    Optional<Chargeback> findById(String id);

    Chargeback save(Chargeback value);

    List<Chargeback> findByRiskBand(String riskBand);
    List<Chargeback> findByApprovedBy(String approvedBy);
    List<Chargeback> findByReasonCode(String reasonCode);
    List<Chargeback> findByDueDate(LocalDate dueDate);
    List<Chargeback> findByRegion(String region);
    List<Chargeback> findByStatus(String status);
    List<Chargeback> findByAccountId(String accountId);
    List<Chargeback> findByCurrency(String currency);
    List<Chargeback> findByBranchCode(String branchCode);
    List<Chargeback> findByNote(String note);
    List<Chargeback> findByReference(String reference);
    List<Chargeback> findByProductCode(String productCode);
    List<Chargeback> findByChannel(String channel);
    List<Chargeback> findByExternalId(String externalId);
}
