package com.brackenholt.cards.admin.repository;

import com.brackenholt.cards.admin.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByRiskBand(String riskBand);
    List<Token> findByEffectiveDate(LocalDate effectiveDate);
    List<Token> findByProductCode(String productCode);
    List<Token> findByCurrency(String currency);
    List<Token> findByRegion(String region);
    List<Token> findByAccountId(String accountId);
    List<Token> findByNote(String note);
    List<Token> findByBranchCode(String branchCode);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByCustomerId(String customerId);
    List<Token> findByExpiryDate(LocalDate expiryDate);
    List<Token> findByReference(String reference);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByApprovedBy(String approvedBy);
}
