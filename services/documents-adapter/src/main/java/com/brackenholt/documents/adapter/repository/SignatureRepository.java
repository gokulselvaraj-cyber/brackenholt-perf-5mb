package com.brackenholt.documents.adapter.repository;

import com.brackenholt.documents.adapter.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByNote(String note);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByReference(String reference);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByChannel(String channel);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByStatus(String status);
}
