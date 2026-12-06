package com.brackenholt.documents.insights.service;

import com.brackenholt.documents.insights.domain.RetentionRule;
import com.brackenholt.documents.insights.repository.RetentionRuleRepository;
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
        if (rule1Attempts(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2Term(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3Amount(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4Priority(retentionRule)) {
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
        if (rule8RatePercent(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9Attempts(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10Term(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11Amount(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12Priority(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13FeeAmount(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14Score(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15LimitAmount(retentionRule)) {
            problems.add("RETENT_15");
        }
        return problems;
    }

    /** RETENT_01: attempts >= 20. */
    boolean rule1Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 20;
    }

    /** RETENT_02: term >= 36. */
    boolean rule2Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 36;
    }

    /** RETENT_03: amount >= 10000. */
    boolean rule3Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_04: priority > 34. */
    boolean rule4Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 34;
    }

    /** RETENT_05: feeAmount > 10000. */
    boolean rule5FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_06: score < 27. */
    boolean rule6Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 27;
    }

    /** RETENT_07: limitAmount > 10000. */
    boolean rule7LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_08: ratePercent > 4.7. */
    boolean rule8RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("4.7")) > 0;
    }

    /** RETENT_09: attempts >= 12. */
    boolean rule9Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 12;
    }

    /** RETENT_10: term > 19. */
    boolean rule10Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 19;
    }

    /** RETENT_11: amount >= 2500. */
    boolean rule11Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_12: priority >= 30. */
    boolean rule12Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 30;
    }

    /** RETENT_13: feeAmount < 5000. */
    boolean rule13FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_14: score < 32. */
    boolean rule14Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 32;
    }

    /** RETENT_15: limitAmount > 5000. */
    boolean rule15LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}
