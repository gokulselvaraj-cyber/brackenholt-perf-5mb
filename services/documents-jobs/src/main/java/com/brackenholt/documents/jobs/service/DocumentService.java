package com.brackenholt.documents.jobs.service;

import com.brackenholt.documents.jobs.domain.Document;
import com.brackenholt.documents.jobs.repository.DocumentRepository;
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
        if (rule2Priority(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3RatePercent(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Term(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5Amount(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6LimitAmount(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Attempts(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8Score(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9FeeAmount(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10Priority(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11RatePercent(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12Term(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13Amount(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14LimitAmount(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Attempts(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16Score(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17FeeAmount(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18Priority(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19RatePercent(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20Term(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21Amount(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22LimitAmount(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Attempts(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24Score(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25FeeAmount(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26Priority(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27RatePercent(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28Term(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29Amount(document)) {
            problems.add("DOCUME_29");
        }
        return problems;
    }

    /** DOCUME_01: feeAmount >= 500. */
    boolean rule1FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_02: priority < 13. */
    boolean rule2Priority(Document document) {
        return document.getPriority() < 13;
    }

    /** DOCUME_03: ratePercent >= 29.67. */
    boolean rule3RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("29.67")) >= 0;
    }

    /** DOCUME_04: term < 12. */
    boolean rule4Term(Document document) {
        return document.getTerm() < 12;
    }

    /** DOCUME_05: amount < 10000. */
    boolean rule5Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_06: limitAmount > 1000. */
    boolean rule6LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_07: attempts >= 8. */
    boolean rule7Attempts(Document document) {
        return document.getAttempts() >= 8;
    }

    /** DOCUME_08: score > 9. */
    boolean rule8Score(Document document) {
        return document.getScore() > 9;
    }

    /** DOCUME_09: feeAmount > 5000. */
    boolean rule9FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_10: priority < 31. */
    boolean rule10Priority(Document document) {
        return document.getPriority() < 31;
    }

    /** DOCUME_11: ratePercent > 4.27. */
    boolean rule11RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("4.27")) > 0;
    }

    /** DOCUME_12: term < 16. */
    boolean rule12Term(Document document) {
        return document.getTerm() < 16;
    }

    /** DOCUME_13: amount > 500. */
    boolean rule13Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_14: limitAmount > 2500. */
    boolean rule14LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_15: attempts > 29. */
    boolean rule15Attempts(Document document) {
        return document.getAttempts() > 29;
    }

    /** DOCUME_16: score < 21. */
    boolean rule16Score(Document document) {
        return document.getScore() < 21;
    }

    /** DOCUME_17: feeAmount >= 10000. */
    boolean rule17FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_18: priority >= 34. */
    boolean rule18Priority(Document document) {
        return document.getPriority() >= 34;
    }

    /** DOCUME_19: ratePercent > 29.43. */
    boolean rule19RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("29.43")) > 0;
    }

    /** DOCUME_20: term > 25. */
    boolean rule20Term(Document document) {
        return document.getTerm() > 25;
    }

    /** DOCUME_21: amount >= 25000. */
    boolean rule21Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_22: limitAmount >= 500. */
    boolean rule22LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_23: attempts < 26. */
    boolean rule23Attempts(Document document) {
        return document.getAttempts() < 26;
    }

    /** DOCUME_24: score < 14. */
    boolean rule24Score(Document document) {
        return document.getScore() < 14;
    }

    /** DOCUME_25: feeAmount < 500. */
    boolean rule25FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_26: priority > 10. */
    boolean rule26Priority(Document document) {
        return document.getPriority() > 10;
    }

    /** DOCUME_27: ratePercent < 2.59. */
    boolean rule27RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("2.59")) < 0;
    }

    /** DOCUME_28: term > 15. */
    boolean rule28Term(Document document) {
        return document.getTerm() > 15;
    }

    /** DOCUME_29: amount > 5000. */
    boolean rule29Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}
