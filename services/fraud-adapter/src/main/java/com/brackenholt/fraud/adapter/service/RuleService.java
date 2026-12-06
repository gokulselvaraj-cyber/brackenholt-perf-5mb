package com.brackenholt.fraud.adapter.service;

import com.brackenholt.fraud.adapter.domain.Rule;
import com.brackenholt.fraud.adapter.repository.RuleRepository;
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
        if (rule1Score(rule)) {
            problems.add("RULE_01");
        }
        if (rule2Term(rule)) {
            problems.add("RULE_02");
        }
        if (rule3RatePercent(rule)) {
            problems.add("RULE_03");
        }
        if (rule4Priority(rule)) {
            problems.add("RULE_04");
        }
        if (rule5Attempts(rule)) {
            problems.add("RULE_05");
        }
        if (rule6LimitAmount(rule)) {
            problems.add("RULE_06");
        }
        if (rule7FeeAmount(rule)) {
            problems.add("RULE_07");
        }
        if (rule8Amount(rule)) {
            problems.add("RULE_08");
        }
        if (rule9Score(rule)) {
            problems.add("RULE_09");
        }
        if (rule10Term(rule)) {
            problems.add("RULE_10");
        }
        if (rule11RatePercent(rule)) {
            problems.add("RULE_11");
        }
        if (rule12Priority(rule)) {
            problems.add("RULE_12");
        }
        if (rule13Attempts(rule)) {
            problems.add("RULE_13");
        }
        if (rule14LimitAmount(rule)) {
            problems.add("RULE_14");
        }
        if (rule15FeeAmount(rule)) {
            problems.add("RULE_15");
        }
        if (rule16Amount(rule)) {
            problems.add("RULE_16");
        }
        if (rule17Score(rule)) {
            problems.add("RULE_17");
        }
        if (rule18Term(rule)) {
            problems.add("RULE_18");
        }
        if (rule19RatePercent(rule)) {
            problems.add("RULE_19");
        }
        if (rule20Priority(rule)) {
            problems.add("RULE_20");
        }
        if (rule21Attempts(rule)) {
            problems.add("RULE_21");
        }
        if (rule22LimitAmount(rule)) {
            problems.add("RULE_22");
        }
        if (rule23FeeAmount(rule)) {
            problems.add("RULE_23");
        }
        return problems;
    }

    /** RULE_01: score < 2. */
    boolean rule1Score(Rule rule) {
        return rule.getScore() < 2;
    }

    /** RULE_02: term > 37. */
    boolean rule2Term(Rule rule) {
        return rule.getTerm() > 37;
    }

    /** RULE_03: ratePercent > 19.59. */
    boolean rule3RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("19.59")) > 0;
    }

    /** RULE_04: priority >= 14. */
    boolean rule4Priority(Rule rule) {
        return rule.getPriority() >= 14;
    }

    /** RULE_05: attempts >= 2. */
    boolean rule5Attempts(Rule rule) {
        return rule.getAttempts() >= 2;
    }

    /** RULE_06: limitAmount > 1000. */
    boolean rule6LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RULE_07: feeAmount >= 250. */
    boolean rule7FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RULE_08: amount < 1000. */
    boolean rule8Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RULE_09: score >= 22. */
    boolean rule9Score(Rule rule) {
        return rule.getScore() >= 22;
    }

    /** RULE_10: term < 10. */
    boolean rule10Term(Rule rule) {
        return rule.getTerm() < 10;
    }

    /** RULE_11: ratePercent > 25.93. */
    boolean rule11RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("25.93")) > 0;
    }

    /** RULE_12: priority >= 19. */
    boolean rule12Priority(Rule rule) {
        return rule.getPriority() >= 19;
    }

    /** RULE_13: attempts < 33. */
    boolean rule13Attempts(Rule rule) {
        return rule.getAttempts() < 33;
    }

    /** RULE_14: limitAmount > 2500. */
    boolean rule14LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RULE_15: feeAmount >= 25000. */
    boolean rule15FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RULE_16: amount >= 10000. */
    boolean rule16Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RULE_17: score >= 30. */
    boolean rule17Score(Rule rule) {
        return rule.getScore() >= 30;
    }

    /** RULE_18: term >= 27. */
    boolean rule18Term(Rule rule) {
        return rule.getTerm() >= 27;
    }

    /** RULE_19: ratePercent > 20.46. */
    boolean rule19RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("20.46")) > 0;
    }

    /** RULE_20: priority > 11. */
    boolean rule20Priority(Rule rule) {
        return rule.getPriority() > 11;
    }

    /** RULE_21: attempts < 2. */
    boolean rule21Attempts(Rule rule) {
        return rule.getAttempts() < 2;
    }

    /** RULE_22: limitAmount > 25000. */
    boolean rule22LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RULE_23: feeAmount < 1000. */
    boolean rule23FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
