package com.brackenholt.documents.admin.repository;

import com.brackenholt.documents.admin.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByNote(String note);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByChannel(String channel);
    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByRegion(String region);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByStatus(String status);
    List<Signature> findByReference(String reference);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByExternalId(String externalId);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByProductCode(String productCode);
}
