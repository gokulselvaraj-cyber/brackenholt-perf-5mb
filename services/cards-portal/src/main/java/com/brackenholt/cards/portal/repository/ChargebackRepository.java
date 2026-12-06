package com.brackenholt.cards.portal.repository;

import com.brackenholt.cards.portal.domain.Chargeback;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargebackRepository {

    Optional<Chargeback> findById(String id);

    Chargeback save(Chargeback value);

    List<Chargeback> findByNote(String note);
    List<Chargeback> findByBranchCode(String branchCode);
    List<Chargeback> findByProductCode(String productCode);
    List<Chargeback> findByAccountId(String accountId);
    List<Chargeback> findByRiskBand(String riskBand);
    List<Chargeback> findByExternalId(String externalId);
    List<Chargeback> findByEffectiveDate(LocalDate effectiveDate);
    List<Chargeback> findByApprovedBy(String approvedBy);
    List<Chargeback> findByExpiryDate(LocalDate expiryDate);
    List<Chargeback> findByReference(String reference);
    List<Chargeback> findByCurrency(String currency);
}
