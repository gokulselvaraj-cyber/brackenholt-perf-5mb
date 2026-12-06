package com.brackenholt.cards.gateway.repository;

import com.brackenholt.cards.gateway.domain.CardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardAccountRepository {

    Optional<CardAccount> findById(String id);

    CardAccount save(CardAccount value);

    List<CardAccount> findByCurrency(String currency);
    List<CardAccount> findByCustomerId(String customerId);
    List<CardAccount> findByExternalId(String externalId);
    List<CardAccount> findByDueDate(LocalDate dueDate);
    List<CardAccount> findByProductCode(String productCode);
    List<CardAccount> findByRiskBand(String riskBand);
    List<CardAccount> findByReference(String reference);
    List<CardAccount> findByChannel(String channel);
    List<CardAccount> findByStatus(String status);
    List<CardAccount> findByApprovedBy(String approvedBy);
    List<CardAccount> findByAccountId(String accountId);
    List<CardAccount> findByExpiryDate(LocalDate expiryDate);
    List<CardAccount> findByReasonCode(String reasonCode);
}
