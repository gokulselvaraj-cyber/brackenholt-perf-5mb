package com.brackenholt.documents.insights.repository;

import com.brackenholt.documents.insights.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByExternalId(String externalId);
    List<Document> findByCustomerId(String customerId);
    List<Document> findByProductCode(String productCode);
    List<Document> findByDueDate(LocalDate dueDate);
    List<Document> findByApprovedBy(String approvedBy);
    List<Document> findByChannel(String channel);
    List<Document> findByReference(String reference);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByCurrency(String currency);
    List<Document> findByStatus(String status);
    List<Document> findByReasonCode(String reasonCode);
}
