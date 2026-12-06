package com.brackenholt.documents.jobs.repository;

import com.brackenholt.documents.jobs.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByReasonCode(String reasonCode);
    List<Document> findByRiskBand(String riskBand);
    List<Document> findByNote(String note);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByApprovedBy(String approvedBy);
    List<Document> findByRegion(String region);
    List<Document> findByExternalId(String externalId);
    List<Document> findByDueDate(LocalDate dueDate);
    List<Document> findByAccountId(String accountId);
    List<Document> findByCurrency(String currency);
    List<Document> findByCustomerId(String customerId);
}
