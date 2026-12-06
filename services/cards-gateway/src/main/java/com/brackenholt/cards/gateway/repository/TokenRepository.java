package com.brackenholt.cards.gateway.repository;

import com.brackenholt.cards.gateway.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByExternalId(String externalId);
    List<Token> findByCurrency(String currency);
    List<Token> findByRiskBand(String riskBand);
    List<Token> findByProductCode(String productCode);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByNote(String note);
    List<Token> findByStatus(String status);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByEffectiveDate(LocalDate effectiveDate);
    List<Token> findByExpiryDate(LocalDate expiryDate);
    List<Token> findByReference(String reference);
    List<Token> findByCustomerId(String customerId);
    List<Token> findByAccountId(String accountId);
}
