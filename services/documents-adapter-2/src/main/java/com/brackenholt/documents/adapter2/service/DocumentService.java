package com.brackenholt.documents.adapter2.service;

import com.brackenholt.documents.adapter2.domain.Document;
import com.brackenholt.documents.adapter2.repository.DocumentRepository;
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
        if (rule1RatePercent(document)) {
            problems.add("DOCUME_01");
        }
        if (rule2Amount(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3Term(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4FeeAmount(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5Priority(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6Score(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7LimitAmount(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8Attempts(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9RatePercent(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10Amount(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11Term(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12FeeAmount(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13Priority(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14Score(document)) {
            problems.add("DOCUME_14");
        }
        return problems;
    }

    /** DOCUME_01: ratePercent > 8.32. */
    boolean rule1RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("8.32")) > 0;
    }

    /** DOCUME_02: amount < 5000. */
    boolean rule2Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_03: term >= 26. */
    boolean rule3Term(Document document) {
        return document.getTerm() >= 26;
    }

    /** DOCUME_04: feeAmount >= 1000. */
    boolean rule4FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_05: priority >= 19. */
    boolean rule5Priority(Document document) {
        return document.getPriority() >= 19;
    }

    /** DOCUME_06: score > 3. */
    boolean rule6Score(Document document) {
        return document.getScore() > 3;
    }

    /** DOCUME_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_08: attempts >= 30. */
    boolean rule8Attempts(Document document) {
        return document.getAttempts() >= 30;
    }

    /** DOCUME_09: ratePercent < 28.14. */
    boolean rule9RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("28.14")) < 0;
    }

    /** DOCUME_10: amount < 25000. */
    boolean rule10Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_11: term > 19. */
    boolean rule11Term(Document document) {
        return document.getTerm() > 19;
    }

    /** DOCUME_12: feeAmount >= 10000. */
    boolean rule12FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_13: priority < 39. */
    boolean rule13Priority(Document document) {
        return document.getPriority() < 39;
    }

    /** DOCUME_14: score > 7. */
    boolean rule14Score(Document document) {
        return document.getScore() > 7;
    }
}
