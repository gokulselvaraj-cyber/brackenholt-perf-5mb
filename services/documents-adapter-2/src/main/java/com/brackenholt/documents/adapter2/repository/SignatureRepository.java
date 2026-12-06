package com.brackenholt.documents.adapter2.repository;

import com.brackenholt.documents.adapter2.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByReference(String reference);
    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByChannel(String channel);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByNote(String note);
}
