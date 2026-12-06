package com.brackenholt.cards.portal2.repository;

import com.brackenholt.cards.portal2.domain.CardLimit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardLimitRepository {

    Optional<CardLimit> findById(String id);

    CardLimit save(CardLimit value);

    List<CardLimit> findByCurrency(String currency);
    List<CardLimit> findByExpiryDate(LocalDate expiryDate);
    List<CardLimit> findByEffectiveDate(LocalDate effectiveDate);
    List<CardLimit> findByRiskBand(String riskBand);
    List<CardLimit> findByBranchCode(String branchCode);
    List<CardLimit> findByCustomerId(String customerId);
    List<CardLimit> findByStatus(String status);
    List<CardLimit> findByApprovedBy(String approvedBy);
    List<CardLimit> findByReference(String reference);
    List<CardLimit> findByDueDate(LocalDate dueDate);
    List<CardLimit> findByReasonCode(String reasonCode);
    List<CardLimit> findByExternalId(String externalId);
}
