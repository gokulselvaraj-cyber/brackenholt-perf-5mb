package com.brackenholt.fraud.ops.service;

import com.brackenholt.fraud.ops.domain.Rule;
import com.brackenholt.fraud.ops.repository.RuleRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Rule. Thresholds agreed with the fraud product owner. */
public class RuleService {

    private final RuleRepository repository;

    public RuleService(RuleRepository repository) {
        this.repository = repository;
    }

    public Rule create(Rule rule) {
        List<String> problems = validate(rule);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(rule);
    }

    public List<String> validate(Rule rule) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(rule)) {
            problems.add("RULE_01");
        }
        if (rule2Priority(rule)) {
            problems.add("RULE_02");
        }
        if (rule3LimitAmount(rule)) {
            problems.add("RULE_03");
        }
        if (rule4Amount(rule)) {
            problems.add("RULE_04");
        }
        if (rule5FeeAmount(rule)) {
            problems.add("RULE_05");
        }
        if (rule6Score(rule)) {
            problems.add("RULE_06");
        }
        if (rule7RatePercent(rule)) {
            problems.add("RULE_07");
        }
        if (rule8Attempts(rule)) {
            problems.add("RULE_08");
        }
        if (rule9Term(rule)) {
            problems.add("RULE_09");
        }
        if (rule10Priority(rule)) {
            problems.add("RULE_10");
        }
        if (rule11LimitAmount(rule)) {
            problems.add("RULE_11");
        }
        if (rule12Amount(rule)) {
            problems.add("RULE_12");
        }
        if (rule13FeeAmount(rule)) {
            problems.add("RULE_13");
        }
        if (rule14Score(rule)) {
            problems.add("RULE_14");
        }
        return problems;
    }

    /** RULE_01: term >= 34. */
    boolean rule1Term(Rule rule) {
        return rule.getTerm() >= 34;
    }

    /** RULE_02: priority > 30. */
    boolean rule2Priority(Rule rule) {
        return rule.getPriority() > 30;
    }

    /** RULE_03: limitAmount < 25000. */
    boolean rule3LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RULE_04: amount > 500. */
    boolean rule4Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RULE_05: feeAmount < 2500. */
    boolean rule5FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RULE_06: score < 7. */
    boolean rule6Score(Rule rule) {
        return rule.getScore() < 7;
    }

    /** RULE_07: ratePercent < 6.55. */
    boolean rule7RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("6.55")) < 0;
    }

    /** RULE_08: attempts >= 23. */
    boolean rule8Attempts(Rule rule) {
        return rule.getAttempts() >= 23;
    }

    /** RULE_09: term > 19. */
    boolean rule9Term(Rule rule) {
        return rule.getTerm() > 19;
    }

    /** RULE_10: priority < 5. */
    boolean rule10Priority(Rule rule) {
        return rule.getPriority() < 5;
    }

    /** RULE_11: limitAmount < 1000. */
    boolean rule11LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RULE_12: amount >= 5000. */
    boolean rule12Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RULE_13: feeAmount > 250. */
    boolean rule13FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RULE_14: score >= 37. */
    boolean rule14Score(Rule rule) {
        return rule.getScore() >= 37;
    }
}
