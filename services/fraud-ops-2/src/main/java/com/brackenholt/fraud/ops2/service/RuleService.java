package com.brackenholt.fraud.ops2.service;

import com.brackenholt.fraud.ops2.domain.Rule;
import com.brackenholt.fraud.ops2.repository.RuleRepository;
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
        if (rule1LimitAmount(rule)) {
            problems.add("RULE_01");
        }
        if (rule2Priority(rule)) {
            problems.add("RULE_02");
        }
        if (rule3RatePercent(rule)) {
            problems.add("RULE_03");
        }
        if (rule4Amount(rule)) {
            problems.add("RULE_04");
        }
        if (rule5Term(rule)) {
            problems.add("RULE_05");
        }
        if (rule6FeeAmount(rule)) {
            problems.add("RULE_06");
        }
        if (rule7Attempts(rule)) {
            problems.add("RULE_07");
        }
        if (rule8Score(rule)) {
            problems.add("RULE_08");
        }
        if (rule9LimitAmount(rule)) {
            problems.add("RULE_09");
        }
        if (rule10Priority(rule)) {
            problems.add("RULE_10");
        }
        if (rule11RatePercent(rule)) {
            problems.add("RULE_11");
        }
        if (rule12Amount(rule)) {
            problems.add("RULE_12");
        }
        if (rule13Term(rule)) {
            problems.add("RULE_13");
        }
        if (rule14FeeAmount(rule)) {
            problems.add("RULE_14");
        }
        if (rule15Attempts(rule)) {
            problems.add("RULE_15");
        }
        if (rule16Score(rule)) {
            problems.add("RULE_16");
        }
        if (rule17LimitAmount(rule)) {
            problems.add("RULE_17");
        }
        if (rule18Priority(rule)) {
            problems.add("RULE_18");
        }
        if (rule19RatePercent(rule)) {
            problems.add("RULE_19");
        }
        if (rule20Amount(rule)) {
            problems.add("RULE_20");
        }
        if (rule21Term(rule)) {
            problems.add("RULE_21");
        }
        if (rule22FeeAmount(rule)) {
            problems.add("RULE_22");
        }
        if (rule23Attempts(rule)) {
            problems.add("RULE_23");
        }
        if (rule24Score(rule)) {
            problems.add("RULE_24");
        }
        if (rule25LimitAmount(rule)) {
            problems.add("RULE_25");
        }
        if (rule26Priority(rule)) {
            problems.add("RULE_26");
        }
        if (rule27RatePercent(rule)) {
            problems.add("RULE_27");
        }
        if (rule28Amount(rule)) {
            problems.add("RULE_28");
        }
        if (rule29Term(rule)) {
            problems.add("RULE_29");
        }
        return problems;
    }

    /** RULE_01: limitAmount >= 2500. */
    boolean rule1LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RULE_02: priority > 24. */
    boolean rule2Priority(Rule rule) {
        return rule.getPriority() > 24;
    }

    /** RULE_03: ratePercent < 11.55. */
    boolean rule3RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("11.55")) < 0;
    }

    /** RULE_04: amount > 5000. */
    boolean rule4Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RULE_05: term >= 13. */
    boolean rule5Term(Rule rule) {
        return rule.getTerm() >= 13;
    }

    /** RULE_06: feeAmount >= 2500. */
    boolean rule6FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RULE_07: attempts < 39. */
    boolean rule7Attempts(Rule rule) {
        return rule.getAttempts() < 39;
    }

    /** RULE_08: score > 15. */
    boolean rule8Score(Rule rule) {
        return rule.getScore() > 15;
    }

    /** RULE_09: limitAmount > 250. */
    boolean rule9LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RULE_10: priority >= 15. */
    boolean rule10Priority(Rule rule) {
        return rule.getPriority() >= 15;
    }

    /** RULE_11: ratePercent < 12.08. */
    boolean rule11RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("12.08")) < 0;
    }

    /** RULE_12: amount > 10000. */
    boolean rule12Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RULE_13: term < 39. */
    boolean rule13Term(Rule rule) {
        return rule.getTerm() < 39;
    }

    /** RULE_14: feeAmount < 250. */
    boolean rule14FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RULE_15: attempts >= 7. */
    boolean rule15Attempts(Rule rule) {
        return rule.getAttempts() >= 7;
    }

    /** RULE_16: score >= 27. */
    boolean rule16Score(Rule rule) {
        return rule.getScore() >= 27;
    }

    /** RULE_17: limitAmount > 250. */
    boolean rule17LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RULE_18: priority >= 29. */
    boolean rule18Priority(Rule rule) {
        return rule.getPriority() >= 29;
    }

    /** RULE_19: ratePercent > 8.16. */
    boolean rule19RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("8.16")) > 0;
    }

    /** RULE_20: amount >= 5000. */
    boolean rule20Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RULE_21: term < 31. */
    boolean rule21Term(Rule rule) {
        return rule.getTerm() < 31;
    }

    /** RULE_22: feeAmount > 250. */
    boolean rule22FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RULE_23: attempts < 32. */
    boolean rule23Attempts(Rule rule) {
        return rule.getAttempts() < 32;
    }

    /** RULE_24: score > 23. */
    boolean rule24Score(Rule rule) {
        return rule.getScore() > 23;
    }

    /** RULE_25: limitAmount > 10000. */
    boolean rule25LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RULE_26: priority < 20. */
    boolean rule26Priority(Rule rule) {
        return rule.getPriority() < 20;
    }

    /** RULE_27: ratePercent < 21.24. */
    boolean rule27RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("21.24")) < 0;
    }

    /** RULE_28: amount < 1000. */
    boolean rule28Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RULE_29: term >= 18. */
    boolean rule29Term(Rule rule) {
        return rule.getTerm() >= 18;
    }
}
