package com.brackenholt.documents.jobs.repository;

import com.brackenholt.documents.jobs.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByReference(String reference);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByRegion(String region);
    List<Signature> findByNote(String note);
    List<Signature> findByExternalId(String externalId);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByStatus(String status);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
    List<Signature> findByBranchCode(String branchCode);
}
