package com.brackenholt.cards.portal.repository;

import com.brackenholt.cards.portal.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByBranchCode(String branchCode);
    List<Token> findByNote(String note);
    List<Token> findByChannel(String channel);
    List<Token> findByExternalId(String externalId);
    List<Token> findByCurrency(String currency);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByProductCode(String productCode);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByAccountId(String accountId);
    List<Token> findByExpiryDate(LocalDate expiryDate);
    List<Token> findByCustomerId(String customerId);
    List<Token> findByReference(String reference);
}
