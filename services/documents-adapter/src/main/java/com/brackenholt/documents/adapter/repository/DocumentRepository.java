package com.brackenholt.documents.adapter.repository;

import com.brackenholt.documents.adapter.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByNote(String note);
    List<Document> findByDueDate(LocalDate dueDate);
    List<Document> findByChannel(String channel);
    List<Document> findByApprovedBy(String approvedBy);
    List<Document> findByRegion(String region);
    List<Document> findByCurrency(String currency);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByReasonCode(String reasonCode);
    List<Document> findByExternalId(String externalId);
    List<Document> findByCustomerId(String customerId);
    List<Document> findByReference(String reference);
    List<Document> findByAccountId(String accountId);
}
