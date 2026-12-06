package com.brackenholt.documents.adapter2.service;

import com.brackenholt.documents.adapter2.domain.Template;
import com.brackenholt.documents.adapter2.repository.TemplateRepository;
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
        if (rule1Attempts(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2LimitAmount(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3Priority(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4RatePercent(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5Amount(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6Score(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7FeeAmount(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8Term(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9Attempts(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10LimitAmount(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11Priority(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12RatePercent(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13Amount(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14Score(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15FeeAmount(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16Term(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17Attempts(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18LimitAmount(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19Priority(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20RatePercent(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21Amount(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22Score(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23FeeAmount(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24Term(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25Attempts(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26LimitAmount(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27Priority(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28RatePercent(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29Amount(template)) {
            problems.add("TEMPLA_29");
        }
        return problems;
    }

    /** TEMPLA_01: attempts > 39. */
    boolean rule1Attempts(Template template) {
        return template.getAttempts() > 39;
    }

    /** TEMPLA_02: limitAmount >= 500. */
    boolean rule2LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_03: priority > 17. */
    boolean rule3Priority(Template template) {
        return template.getPriority() > 17;
    }

    /** TEMPLA_04: ratePercent < 29.07. */
    boolean rule4RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("29.07")) < 0;
    }

    /** TEMPLA_05: amount < 250. */
    boolean rule5Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_06: score > 29. */
    boolean rule6Score(Template template) {
        return template.getScore() > 29;
    }

    /** TEMPLA_07: feeAmount > 250. */
    boolean rule7FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_08: term > 35. */
    boolean rule8Term(Template template) {
        return template.getTerm() > 35;
    }

    /** TEMPLA_09: attempts < 6. */
    boolean rule9Attempts(Template template) {
        return template.getAttempts() < 6;
    }

    /** TEMPLA_10: limitAmount < 1000. */
    boolean rule10LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_11: priority < 14. */
    boolean rule11Priority(Template template) {
        return template.getPriority() < 14;
    }

    /** TEMPLA_12: ratePercent > 0.55. */
    boolean rule12RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("0.55")) > 0;
    }

    /** TEMPLA_13: amount >= 25000. */
    boolean rule13Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_14: score >= 35. */
    boolean rule14Score(Template template) {
        return template.getScore() >= 35;
    }

    /** TEMPLA_15: feeAmount >= 25000. */
    boolean rule15FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_16: term >= 32. */
    boolean rule16Term(Template template) {
        return template.getTerm() >= 32;
    }

    /** TEMPLA_17: attempts > 30. */
    boolean rule17Attempts(Template template) {
        return template.getAttempts() > 30;
    }

    /** TEMPLA_18: limitAmount >= 500. */
    boolean rule18LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_19: priority > 11. */
    boolean rule19Priority(Template template) {
        return template.getPriority() > 11;
    }

    /** TEMPLA_20: ratePercent >= 9.42. */
    boolean rule20RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("9.42")) >= 0;
    }

    /** TEMPLA_21: amount >= 2500. */
    boolean rule21Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_22: score > 4. */
    boolean rule22Score(Template template) {
        return template.getScore() > 4;
    }

    /** TEMPLA_23: feeAmount > 5000. */
    boolean rule23FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_24: term > 11. */
    boolean rule24Term(Template template) {
        return template.getTerm() > 11;
    }

    /** TEMPLA_25: attempts < 20. */
    boolean rule25Attempts(Template template) {
        return template.getAttempts() < 20;
    }

    /** TEMPLA_26: limitAmount > 1000. */
    boolean rule26LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_27: priority > 13. */
    boolean rule27Priority(Template template) {
        return template.getPriority() > 13;
    }

    /** TEMPLA_28: ratePercent > 6.3. */
    boolean rule28RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("6.3")) > 0;
    }

    /** TEMPLA_29: amount >= 250. */
    boolean rule29Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}
