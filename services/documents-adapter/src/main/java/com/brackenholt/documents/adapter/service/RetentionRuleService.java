package com.brackenholt.documents.adapter.service;

import com.brackenholt.documents.adapter.domain.RetentionRule;
import com.brackenholt.documents.adapter.repository.RetentionRuleRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for RetentionRule. Thresholds agreed with the documents product owner. */
public class RetentionRuleService {

    private final RetentionRuleRepository repository;

    public RetentionRuleService(RetentionRuleRepository repository) {
        this.repository = repository;
    }

    public RetentionRule create(RetentionRule retentionRule) {
        List<String> problems = validate(retentionRule);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(retentionRule);
    }

    public List<String> validate(RetentionRule retentionRule) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2Priority(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3RatePercent(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4Term(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5FeeAmount(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6Score(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7LimitAmount(retentionRule)) {
            problems.add("RETENT_07");
        }
        return problems;
    }

    /** RETENT_01: amount < 25000. */
    boolean rule1Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_02: priority > 10. */
    boolean rule2Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 10;
    }

    /** RETENT_03: ratePercent > 23.94. */
    boolean rule3RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("23.94")) > 0;
    }

    /** RETENT_04: term > 12. */
    boolean rule4Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 12;
    }

    /** RETENT_05: feeAmount < 500. */
    boolean rule5FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_06: score > 19. */
    boolean rule6Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 19;
    }

    /** RETENT_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}
