package com.brackenholt.cards.portal2.repository;

import com.brackenholt.cards.portal2.domain.Chargeback;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargebackRepository {

    Optional<Chargeback> findById(String id);

    Chargeback save(Chargeback value);

    List<Chargeback> findByReference(String reference);
    List<Chargeback> findByRiskBand(String riskBand);
    List<Chargeback> findByExpiryDate(LocalDate expiryDate);
    List<Chargeback> findByEffectiveDate(LocalDate effectiveDate);
    List<Chargeback> findByApprovedBy(String approvedBy);
    List<Chargeback> findByProductCode(String productCode);
    List<Chargeback> findByCustomerId(String customerId);
    List<Chargeback> findByChannel(String channel);
    List<Chargeback> findByAccountId(String accountId);
    List<Chargeback> findByBranchCode(String branchCode);
}
