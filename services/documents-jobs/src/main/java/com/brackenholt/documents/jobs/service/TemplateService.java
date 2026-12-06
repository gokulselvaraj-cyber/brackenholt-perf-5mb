package com.brackenholt.documents.jobs.service;

import com.brackenholt.documents.jobs.domain.Template;
import com.brackenholt.documents.jobs.repository.TemplateRepository;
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
        if (rule1Term(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2Priority(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3Score(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4Amount(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5FeeAmount(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6Attempts(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7LimitAmount(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8RatePercent(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9Term(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10Priority(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11Score(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12Amount(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13FeeAmount(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14Attempts(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15LimitAmount(template)) {
            problems.add("TEMPLA_15");
        }
        return problems;
    }

    /** TEMPLA_01: term >= 20. */
    boolean rule1Term(Template template) {
        return template.getTerm() >= 20;
    }

    /** TEMPLA_02: priority >= 36. */
    boolean rule2Priority(Template template) {
        return template.getPriority() >= 36;
    }

    /** TEMPLA_03: score > 11. */
    boolean rule3Score(Template template) {
        return template.getScore() > 11;
    }

    /** TEMPLA_04: amount < 10000. */
    boolean rule4Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_05: feeAmount < 10000. */
    boolean rule5FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_06: attempts >= 24. */
    boolean rule6Attempts(Template template) {
        return template.getAttempts() >= 24;
    }

    /** TEMPLA_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_08: ratePercent > 4.71. */
    boolean rule8RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("4.71")) > 0;
    }

    /** TEMPLA_09: term > 3. */
    boolean rule9Term(Template template) {
        return template.getTerm() > 3;
    }

    /** TEMPLA_10: priority < 27. */
    boolean rule10Priority(Template template) {
        return template.getPriority() < 27;
    }

    /** TEMPLA_11: score >= 37. */
    boolean rule11Score(Template template) {
        return template.getScore() >= 37;
    }

    /** TEMPLA_12: amount > 2500. */
    boolean rule12Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_13: feeAmount > 5000. */
    boolean rule13FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_14: attempts < 9. */
    boolean rule14Attempts(Template template) {
        return template.getAttempts() < 9;
    }

    /** TEMPLA_15: limitAmount > 25000. */
    boolean rule15LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }
}
