package com.brackenholt.documents.insights.service;

import com.brackenholt.documents.insights.domain.Document;
import com.brackenholt.documents.insights.repository.DocumentRepository;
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
        if (rule1Term(document)) {
            problems.add("DOCUME_01");
        }
        if (rule2LimitAmount(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3FeeAmount(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Amount(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5RatePercent(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6Attempts(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Priority(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8Score(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9Term(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10LimitAmount(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11FeeAmount(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12Amount(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13RatePercent(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14Attempts(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Priority(document)) {
            problems.add("DOCUME_15");
        }
        return problems;
    }

    /** DOCUME_01: term < 19. */
    boolean rule1Term(Document document) {
        return document.getTerm() < 19;
    }

    /** DOCUME_02: limitAmount > 5000. */
    boolean rule2LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_03: feeAmount > 250. */
    boolean rule3FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_04: amount < 10000. */
    boolean rule4Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_05: ratePercent < 6.68. */
    boolean rule5RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("6.68")) < 0;
    }

    /** DOCUME_06: attempts >= 33. */
    boolean rule6Attempts(Document document) {
        return document.getAttempts() >= 33;
    }

    /** DOCUME_07: priority >= 11. */
    boolean rule7Priority(Document document) {
        return document.getPriority() >= 11;
    }

    /** DOCUME_08: score < 27. */
    boolean rule8Score(Document document) {
        return document.getScore() < 27;
    }

    /** DOCUME_09: term < 17. */
    boolean rule9Term(Document document) {
        return document.getTerm() < 17;
    }

    /** DOCUME_10: limitAmount > 10000. */
    boolean rule10LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_11: feeAmount < 1000. */
    boolean rule11FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_12: amount > 250. */
    boolean rule12Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_13: ratePercent > 8.25. */
    boolean rule13RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("8.25")) > 0;
    }

    /** DOCUME_14: attempts >= 15. */
    boolean rule14Attempts(Document document) {
        return document.getAttempts() >= 15;
    }

    /** DOCUME_15: priority < 3. */
    boolean rule15Priority(Document document) {
        return document.getPriority() < 3;
    }
}
