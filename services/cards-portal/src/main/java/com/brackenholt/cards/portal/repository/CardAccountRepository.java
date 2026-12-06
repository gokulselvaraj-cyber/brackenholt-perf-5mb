package com.brackenholt.cards.portal.repository;

import com.brackenholt.cards.portal.domain.CardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardAccountRepository {

    Optional<CardAccount> findById(String id);

    CardAccount save(CardAccount value);

    List<CardAccount> findByBranchCode(String branchCode);
    List<CardAccount> findByDueDate(LocalDate dueDate);
    List<CardAccount> findByReference(String reference);
    List<CardAccount> findByCurrency(String currency);
    List<CardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<CardAccount> findByExternalId(String externalId);
    List<CardAccount> findByCustomerId(String customerId);
    List<CardAccount> findByAccountId(String accountId);
    List<CardAccount> findByExpiryDate(LocalDate expiryDate);
    List<CardAccount> findByProductCode(String productCode);
    List<CardAccount> findByApprovedBy(String approvedBy);
    List<CardAccount> findByChannel(String channel);
}
