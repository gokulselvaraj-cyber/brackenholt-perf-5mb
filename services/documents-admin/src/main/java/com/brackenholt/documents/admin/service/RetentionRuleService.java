package com.brackenholt.documents.admin.service;

import com.brackenholt.documents.admin.domain.RetentionRule;
import com.brackenholt.documents.admin.repository.RetentionRuleRepository;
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
        if (rule1Priority(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2LimitAmount(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3Score(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4FeeAmount(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5Amount(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6Attempts(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7Term(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8RatePercent(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9Priority(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10LimitAmount(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11Score(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12FeeAmount(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13Amount(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14Attempts(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15Term(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16RatePercent(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17Priority(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18LimitAmount(retentionRule)) {
            problems.add("RETENT_18");
        }
        if (rule19Score(retentionRule)) {
            problems.add("RETENT_19");
        }
        if (rule20FeeAmount(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21Amount(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22Attempts(retentionRule)) {
            problems.add("RETENT_22");
        }
        return problems;
    }

    /** RETENT_01: priority > 18. */
    boolean rule1Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 18;
    }

    /** RETENT_02: limitAmount > 5000. */
    boolean rule2LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_03: score >= 4. */
    boolean rule3Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 4;
    }

    /** RETENT_04: feeAmount < 500. */
    boolean rule4FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_05: amount < 1000. */
    boolean rule5Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_06: attempts < 31. */
    boolean rule6Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 31;
    }

    /** RETENT_07: term > 11. */
    boolean rule7Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 11;
    }

    /** RETENT_08: ratePercent >= 21.89. */
    boolean rule8RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("21.89")) >= 0;
    }

    /** RETENT_09: priority < 24. */
    boolean rule9Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 24;
    }

    /** RETENT_10: limitAmount < 1000. */
    boolean rule10LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_11: score < 33. */
    boolean rule11Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 33;
    }

    /** RETENT_12: feeAmount > 250. */
    boolean rule12FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_13: amount > 25000. */
    boolean rule13Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_14: attempts < 27. */
    boolean rule14Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 27;
    }

    /** RETENT_15: term >= 8. */
    boolean rule15Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 8;
    }

    /** RETENT_16: ratePercent < 10.01. */
    boolean rule16RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("10.01")) < 0;
    }

    /** RETENT_17: priority > 25. */
    boolean rule17Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 25;
    }

    /** RETENT_18: limitAmount > 1000. */
    boolean rule18LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_19: score >= 28. */
    boolean rule19Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 28;
    }

    /** RETENT_20: feeAmount > 500. */
    boolean rule20FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_21: amount < 250. */
    boolean rule21Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_22: attempts >= 24. */
    boolean rule22Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 24;
    }
}
