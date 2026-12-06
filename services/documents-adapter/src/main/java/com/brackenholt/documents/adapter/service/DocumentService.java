package com.brackenholt.documents.adapter.service;

import com.brackenholt.documents.adapter.domain.Document;
import com.brackenholt.documents.adapter.repository.DocumentRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Document. Thresholds agreed with the documents product owner. */
public class DocumentService {

    private final DocumentRepository repository;

    public DocumentService(DocumentRepository repository) {
        this.repository = repository;
    }

    public Document create(Document document) {
        List<String> problems = validate(document);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(document);
    }

    public List<String> validate(Document document) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(document)) {
            problems.add("DOCUME_01");
        }
        if (rule2LimitAmount(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3Amount(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Term(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5Attempts(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6Score(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7RatePercent(document)) {
            problems.add("DOCUME_07");
        }
        return problems;
    }

    /** DOCUME_01: feeAmount >= 10000. */
    boolean rule1FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_02: limitAmount > 500. */
    boolean rule2LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_03: amount > 1000. */
    boolean rule3Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_04: term < 36. */
    boolean rule4Term(Document document) {
        return document.getTerm() < 36;
    }

    /** DOCUME_05: attempts < 29. */
    boolean rule5Attempts(Document document) {
        return document.getAttempts() < 29;
    }

    /** DOCUME_06: score > 33. */
    boolean rule6Score(Document document) {
        return document.getScore() > 33;
    }

    /** DOCUME_07: ratePercent > 15.26. */
    boolean rule7RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("15.26")) > 0;
    }
}
