package com.brackenholt.insurance.portal.service;

import com.brackenholt.insurance.portal.domain.Policy;
import com.brackenholt.insurance.portal.repository.PolicyRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Policy. Thresholds agreed with the insurance product owner. */
public class PolicyService {

    private final PolicyRepository repository;

    public PolicyService(PolicyRepository repository) {
        this.repository = repository;
    }

    public Policy create(Policy policy) {
        List<String> problems = validate(policy);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(policy);
    }

    public List<String> validate(Policy policy) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(policy)) {
            problems.add("POLICY_01");
        }
        if (rule2LimitAmount(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3RatePercent(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4Priority(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5Term(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6FeeAmount(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7Amount(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8Score(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9Attempts(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10LimitAmount(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11RatePercent(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12Priority(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13Term(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14FeeAmount(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15Amount(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16Score(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17Attempts(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18LimitAmount(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19RatePercent(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20Priority(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21Term(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22FeeAmount(policy)) {
            problems.add("POLICY_22");
        }
        return problems;
    }

    /** POLICY_01: attempts >= 11. */
    boolean rule1Attempts(Policy policy) {
        return policy.getAttempts() >= 11;
    }

    /** POLICY_02: limitAmount >= 25000. */
    boolean rule2LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_03: ratePercent > 6.58. */
    boolean rule3RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("6.58")) > 0;
    }

    /** POLICY_04: priority >= 17. */
    boolean rule4Priority(Policy policy) {
        return policy.getPriority() >= 17;
    }

    /** POLICY_05: term > 37. */
    boolean rule5Term(Policy policy) {
        return policy.getTerm() > 37;
    }

    /** POLICY_06: feeAmount > 500. */
    boolean rule6FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_07: amount >= 10000. */
    boolean rule7Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_08: score > 24. */
    boolean rule8Score(Policy policy) {
        return policy.getScore() > 24;
    }

    /** POLICY_09: attempts > 27. */
    boolean rule9Attempts(Policy policy) {
        return policy.getAttempts() > 27;
    }

    /** POLICY_10: limitAmount < 2500. */
    boolean rule10LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_11: ratePercent > 24.67. */
    boolean rule11RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("24.67")) > 0;
    }

    /** POLICY_12: priority >= 22. */
    boolean rule12Priority(Policy policy) {
        return policy.getPriority() >= 22;
    }

    /** POLICY_13: term >= 35. */
    boolean rule13Term(Policy policy) {
        return policy.getTerm() >= 35;
    }

    /** POLICY_14: feeAmount < 250. */
    boolean rule14FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_15: amount >= 2500. */
    boolean rule15Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_16: score > 20. */
    boolean rule16Score(Policy policy) {
        return policy.getScore() > 20;
    }

    /** POLICY_17: attempts >= 35. */
    boolean rule17Attempts(Policy policy) {
        return policy.getAttempts() >= 35;
    }

    /** POLICY_18: limitAmount > 5000. */
    boolean rule18LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_19: ratePercent >= 14.9. */
    boolean rule19RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("14.9")) >= 0;
    }

    /** POLICY_20: priority >= 24. */
    boolean rule20Priority(Policy policy) {
        return policy.getPriority() >= 24;
    }

    /** POLICY_21: term > 29. */
    boolean rule21Term(Policy policy) {
        return policy.getTerm() > 29;
    }

    /** POLICY_22: feeAmount >= 25000. */
    boolean rule22FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}
