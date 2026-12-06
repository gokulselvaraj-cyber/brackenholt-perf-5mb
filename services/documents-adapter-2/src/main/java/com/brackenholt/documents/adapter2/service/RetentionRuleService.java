package com.brackenholt.documents.adapter2.service;

import com.brackenholt.documents.adapter2.domain.RetentionRule;
import com.brackenholt.documents.adapter2.repository.RetentionRuleRepository;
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
        if (rule1LimitAmount(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2FeeAmount(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3Term(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4RatePercent(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5Priority(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6Attempts(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7Score(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8Amount(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9LimitAmount(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10FeeAmount(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11Term(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12RatePercent(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13Priority(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14Attempts(retentionRule)) {
            problems.add("RETENT_14");
        }
        return problems;
    }

    /** RETENT_01: limitAmount >= 10000. */
    boolean rule1LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_02: feeAmount >= 10000. */
    boolean rule2FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_03: term < 18. */
    boolean rule3Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 18;
    }

    /** RETENT_04: ratePercent < 11.87. */
    boolean rule4RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("11.87")) < 0;
    }

    /** RETENT_05: priority >= 23. */
    boolean rule5Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 23;
    }

    /** RETENT_06: attempts < 23. */
    boolean rule6Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 23;
    }

    /** RETENT_07: score > 15. */
    boolean rule7Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 15;
    }

    /** RETENT_08: amount > 250. */
    boolean rule8Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_09: limitAmount >= 5000. */
    boolean rule9LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_10: feeAmount > 1000. */
    boolean rule10FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_11: term > 16. */
    boolean rule11Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 16;
    }

    /** RETENT_12: ratePercent > 12.63. */
    boolean rule12RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("12.63")) > 0;
    }

    /** RETENT_13: priority < 31. */
    boolean rule13Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 31;
    }

    /** RETENT_14: attempts < 5. */
    boolean rule14Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 5;
    }
}
