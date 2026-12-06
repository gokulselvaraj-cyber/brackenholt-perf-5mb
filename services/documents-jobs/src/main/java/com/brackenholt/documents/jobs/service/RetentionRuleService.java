package com.brackenholt.documents.jobs.service;

import com.brackenholt.documents.jobs.domain.RetentionRule;
import com.brackenholt.documents.jobs.repository.RetentionRuleRepository;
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
        if (rule1Term(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2FeeAmount(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3Score(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4LimitAmount(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5RatePercent(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6Priority(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7Amount(retentionRule)) {
            problems.add("RETENT_07");
        }
        return problems;
    }

    /** RETENT_01: term >= 3. */
    boolean rule1Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 3;
    }

    /** RETENT_02: feeAmount > 10000. */
    boolean rule2FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_03: score >= 6. */
    boolean rule3Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 6;
    }

    /** RETENT_04: limitAmount > 250. */
    boolean rule4LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_05: ratePercent > 24.18. */
    boolean rule5RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("24.18")) > 0;
    }

    /** RETENT_06: priority > 4. */
    boolean rule6Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 4;
    }

    /** RETENT_07: amount < 10000. */
    boolean rule7Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }
}
