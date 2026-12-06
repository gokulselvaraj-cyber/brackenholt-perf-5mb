package com.brackenholt.documents.adapter2.repository;

import com.brackenholt.documents.adapter2.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByApprovedBy(String approvedBy);
    List<Document> findByCustomerId(String customerId);
    List<Document> findByProductCode(String productCode);
    List<Document> findByChannel(String channel);
    List<Document> findByRegion(String region);
    List<Document> findByReference(String reference);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByNote(String note);
    List<Document> findByRiskBand(String riskBand);
    List<Document> findByCurrency(String currency);
    List<Document> findByExternalId(String externalId);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByAccountId(String accountId);
    List<Document> findByBranchCode(String branchCode);
}
