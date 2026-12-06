package com.brackenholt.rewards.admin.repository;

import com.brackenholt.rewards.admin.domain.Offer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface OfferRepository {

    Optional<Offer> findById(String id);

    Offer save(Offer value);

    List<Offer> findByExpiryDate(LocalDate expiryDate);
    List<Offer> findByBranchCode(String branchCode);
    List<Offer> findByReasonCode(String reasonCode);
    List<Offer> findByStatus(String status);
    List<Offer> findByChannel(String channel);
    List<Offer> findByRiskBand(String riskBand);
    List<Offer> findByCustomerId(String customerId);
    List<Offer> findByCurrency(String currency);
    List<Offer> findByExternalId(String externalId);
    List<Offer> findByAccountId(String accountId);
    List<Offer> findByNote(String note);
    List<Offer> findByEffectiveDate(LocalDate effectiveDate);
}
