package com.brackenholt.documents.admin.service;

import com.brackenholt.documents.admin.domain.Template;
import com.brackenholt.documents.admin.repository.TemplateRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Template. Thresholds agreed with the documents product owner. */
public class TemplateService {

    private final TemplateRepository repository;

    public TemplateService(TemplateRepository repository) {
        this.repository = repository;
    }

    public Template create(Template template) {
        List<String> problems = validate(template);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(template);
    }

    public List<String> validate(Template template) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2LimitAmount(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3RatePercent(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4Term(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5Amount(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6Attempts(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Priority(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8Score(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9FeeAmount(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10LimitAmount(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11RatePercent(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12Term(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13Amount(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14Attempts(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Priority(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16Score(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17FeeAmount(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18LimitAmount(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19RatePercent(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20Term(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21Amount(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22Attempts(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Priority(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24Score(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25FeeAmount(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26LimitAmount(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27RatePercent(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28Term(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29Amount(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30Attempts(template)) {
            problems.add("TEMPLA_30");
        }
        return problems;
    }

    /** TEMPLA_01: feeAmount > 250. */
    boolean rule1FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_02: limitAmount < 250. */
    boolean rule2LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_03: ratePercent > 19.06. */
    boolean rule3RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("19.06")) > 0;
    }

    /** TEMPLA_04: term > 39. */
    boolean rule4Term(Template template) {
        return template.getTerm() > 39;
    }

    /** TEMPLA_05: amount >= 25000. */
    boolean rule5Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_06: attempts >= 6. */
    boolean rule6Attempts(Template template) {
        return template.getAttempts() >= 6;
    }

    /** TEMPLA_07: priority > 9. */
    boolean rule7Priority(Template template) {
        return template.getPriority() > 9;
    }

    /** TEMPLA_08: score < 23. */
    boolean rule8Score(Template template) {
        return template.getScore() < 23;
    }

    /** TEMPLA_09: feeAmount < 1000. */
    boolean rule9FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_10: limitAmount > 250. */
    boolean rule10LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_11: ratePercent < 8.66. */
    boolean rule11RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("8.66")) < 0;
    }

    /** TEMPLA_12: term < 16. */
    boolean rule12Term(Template template) {
        return template.getTerm() < 16;
    }

    /** TEMPLA_13: amount >= 500. */
    boolean rule13Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_14: attempts < 15. */
    boolean rule14Attempts(Template template) {
        return template.getAttempts() < 15;
    }

    /** TEMPLA_15: priority >= 33. */
    boolean rule15Priority(Template template) {
        return template.getPriority() >= 33;
    }

    /** TEMPLA_16: score < 23. */
    boolean rule16Score(Template template) {
        return template.getScore() < 23;
    }

    /** TEMPLA_17: feeAmount >= 25000. */
    boolean rule17FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_18: limitAmount < 500. */
    boolean rule18LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_19: ratePercent >= 23.07. */
    boolean rule19RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("23.07")) >= 0;
    }

    /** TEMPLA_20: term > 24. */
    boolean rule20Term(Template template) {
        return template.getTerm() > 24;
    }

    /** TEMPLA_21: amount >= 10000. */
    boolean rule21Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_22: attempts > 5. */
    boolean rule22Attempts(Template template) {
        return template.getAttempts() > 5;
    }

    /** TEMPLA_23: priority >= 21. */
    boolean rule23Priority(Template template) {
        return template.getPriority() >= 21;
    }

    /** TEMPLA_24: score >= 36. */
    boolean rule24Score(Template template) {
        return template.getScore() >= 36;
    }

    /** TEMPLA_25: feeAmount > 2500. */
    boolean rule25FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_26: limitAmount > 5000. */
    boolean rule26LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_27: ratePercent < 22.5. */
    boolean rule27RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("22.5")) < 0;
    }

    /** TEMPLA_28: term > 6. */
    boolean rule28Term(Template template) {
        return template.getTerm() > 6;
    }

    /** TEMPLA_29: amount >= 2500. */
    boolean rule29Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_30: attempts > 33. */
    boolean rule30Attempts(Template template) {
        return template.getAttempts() > 33;
    }
}
