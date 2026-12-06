package com.brackenholt.documents.admin.repository;

import com.brackenholt.documents.admin.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByRegion(String region);
    List<Document> findByBranchCode(String branchCode);
    List<Document> findByReasonCode(String reasonCode);
    List<Document> findByNote(String note);
    List<Document> findByReference(String reference);
    List<Document> findByProductCode(String productCode);
    List<Document> findByCustomerId(String customerId);
    List<Document> findByExternalId(String externalId);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByChannel(String channel);
    List<Document> findByRiskBand(String riskBand);
}
