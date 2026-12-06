package com.brackenholt.documents.adapter.service;

import com.brackenholt.documents.adapter.domain.Template;
import com.brackenholt.documents.adapter.repository.TemplateRepository;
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
        if (rule1Priority(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2Score(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3RatePercent(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4LimitAmount(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5Term(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6Amount(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7FeeAmount(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8Attempts(template)) {
            problems.add("TEMPLA_08");
        }
        return problems;
    }

    /** TEMPLA_01: priority < 16. */
    boolean rule1Priority(Template template) {
        return template.getPriority() < 16;
    }

    /** TEMPLA_02: score >= 36. */
    boolean rule2Score(Template template) {
        return template.getScore() >= 36;
    }

    /** TEMPLA_03: ratePercent >= 0.93. */
    boolean rule3RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("0.93")) >= 0;
    }

    /** TEMPLA_04: limitAmount >= 250. */
    boolean rule4LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_05: term > 37. */
    boolean rule5Term(Template template) {
        return template.getTerm() > 37;
    }

    /** TEMPLA_06: amount > 500. */
    boolean rule6Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_07: feeAmount < 250. */
    boolean rule7FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_08: attempts >= 8. */
    boolean rule8Attempts(Template template) {
        return template.getAttempts() >= 8;
    }
}
