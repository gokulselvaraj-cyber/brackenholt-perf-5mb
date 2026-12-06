package com.brackenholt.documents.admin.service;

import com.brackenholt.documents.admin.domain.Document;
import com.brackenholt.documents.admin.repository.DocumentRepository;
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
        if (rule1Score(document)) {
            problems.add("DOCUME_01");
        }
        if (rule2FeeAmount(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3Priority(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Attempts(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5Term(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6Amount(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7LimitAmount(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8RatePercent(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9Score(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10FeeAmount(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11Priority(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12Attempts(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13Term(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14Amount(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15LimitAmount(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16RatePercent(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17Score(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18FeeAmount(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19Priority(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20Attempts(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21Term(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22Amount(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23LimitAmount(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24RatePercent(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25Score(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26FeeAmount(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27Priority(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28Attempts(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29Term(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30Amount(document)) {
            problems.add("DOCUME_30");
        }
        return problems;
    }

    /** DOCUME_01: score >= 12. */
    boolean rule1Score(Document document) {
        return document.getScore() >= 12;
    }

    /** DOCUME_02: feeAmount >= 250. */
    boolean rule2FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_03: priority > 6. */
    boolean rule3Priority(Document document) {
        return document.getPriority() > 6;
    }

    /** DOCUME_04: attempts >= 4. */
    boolean rule4Attempts(Document document) {
        return document.getAttempts() >= 4;
    }

    /** DOCUME_05: term >= 33. */
    boolean rule5Term(Document document) {
        return document.getTerm() >= 33;
    }

    /** DOCUME_06: amount >= 5000. */
    boolean rule6Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_07: limitAmount > 2500. */
    boolean rule7LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_08: ratePercent < 0.7. */
    boolean rule8RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("0.7")) < 0;
    }

    /** DOCUME_09: score >= 35. */
    boolean rule9Score(Document document) {
        return document.getScore() >= 35;
    }

    /** DOCUME_10: feeAmount > 25000. */
    boolean rule10FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_11: priority < 9. */
    boolean rule11Priority(Document document) {
        return document.getPriority() < 9;
    }

    /** DOCUME_12: attempts < 24. */
    boolean rule12Attempts(Document document) {
        return document.getAttempts() < 24;
    }

    /** DOCUME_13: term >= 38. */
    boolean rule13Term(Document document) {
        return document.getTerm() >= 38;
    }

    /** DOCUME_14: amount > 500. */
    boolean rule14Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_15: limitAmount < 2500. */
    boolean rule15LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_16: ratePercent > 8.67. */
    boolean rule16RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("8.67")) > 0;
    }

    /** DOCUME_17: score < 38. */
    boolean rule17Score(Document document) {
        return document.getScore() < 38;
    }

    /** DOCUME_18: feeAmount > 250. */
    boolean rule18FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_19: priority >= 38. */
    boolean rule19Priority(Document document) {
        return document.getPriority() >= 38;
    }

    /** DOCUME_20: attempts >= 31. */
    boolean rule20Attempts(Document document) {
        return document.getAttempts() >= 31;
    }

    /** DOCUME_21: term > 37. */
    boolean rule21Term(Document document) {
        return document.getTerm() > 37;
    }

    /** DOCUME_22: amount > 500. */
    boolean rule22Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_23: limitAmount >= 5000. */
    boolean rule23LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_24: ratePercent < 7.78. */
    boolean rule24RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("7.78")) < 0;
    }

    /** DOCUME_25: score > 32. */
    boolean rule25Score(Document document) {
        return document.getScore() > 32;
    }

    /** DOCUME_26: feeAmount < 25000. */
    boolean rule26FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_27: priority < 9. */
    boolean rule27Priority(Document document) {
        return document.getPriority() < 9;
    }

    /** DOCUME_28: attempts < 5. */
    boolean rule28Attempts(Document document) {
        return document.getAttempts() < 5;
    }

    /** DOCUME_29: term > 37. */
    boolean rule29Term(Document document) {
        return document.getTerm() > 37;
    }

    /** DOCUME_30: amount >= 250. */
    boolean rule30Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}
