package com.brackenholt.rewards.insights.repository;

import com.brackenholt.rewards.insights.domain.Offer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface OfferRepository {

    Optional<Offer> findById(String id);

    Offer save(Offer value);

    List<Offer> findByExpiryDate(LocalDate expiryDate);
    List<Offer> findByExternalId(String externalId);
    List<Offer> findByProductCode(String productCode);
    List<Offer> findByNote(String note);
    List<Offer> findByStatus(String status);
    List<Offer> findByCustomerId(String customerId);
    List<Offer> findByCurrency(String currency);
    List<Offer> findByReference(String reference);
    List<Offer> findByReasonCode(String reasonCode);
    List<Offer> findByRiskBand(String riskBand);
    List<Offer> findByRegion(String region);
    List<Offer> findByApprovedBy(String approvedBy);
}
