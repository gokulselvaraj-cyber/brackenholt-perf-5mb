package com.brackenholt.insurance.adapter.service;

import com.brackenholt.insurance.adapter.domain.Policy;
import com.brackenholt.insurance.adapter.repository.PolicyRepository;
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
        if (rule1Term(policy)) {
            problems.add("POLICY_01");
        }
        if (rule2Score(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3Amount(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4RatePercent(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5LimitAmount(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6Attempts(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7FeeAmount(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8Priority(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9Term(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10Score(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11Amount(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12RatePercent(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13LimitAmount(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14Attempts(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15FeeAmount(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16Priority(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17Term(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18Score(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19Amount(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20RatePercent(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21LimitAmount(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22Attempts(policy)) {
            problems.add("POLICY_22");
        }
        if (rule23FeeAmount(policy)) {
            problems.add("POLICY_23");
        }
        if (rule24Priority(policy)) {
            problems.add("POLICY_24");
        }
        if (rule25Term(policy)) {
            problems.add("POLICY_25");
        }
        if (rule26Score(policy)) {
            problems.add("POLICY_26");
        }
        if (rule27Amount(policy)) {
            problems.add("POLICY_27");
        }
        if (rule28RatePercent(policy)) {
            problems.add("POLICY_28");
        }
        if (rule29LimitAmount(policy)) {
            problems.add("POLICY_29");
        }
        return problems;
    }

    /** POLICY_01: term >= 17. */
    boolean rule1Term(Policy policy) {
        return policy.getTerm() >= 17;
    }

    /** POLICY_02: score > 28. */
    boolean rule2Score(Policy policy) {
        return policy.getScore() > 28;
    }

    /** POLICY_03: amount < 10000. */
    boolean rule3Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_04: ratePercent >= 11.92. */
    boolean rule4RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("11.92")) >= 0;
    }

    /** POLICY_05: limitAmount >= 1000. */
    boolean rule5LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_06: attempts < 12. */
    boolean rule6Attempts(Policy policy) {
        return policy.getAttempts() < 12;
    }

    /** POLICY_07: feeAmount > 1000. */
    boolean rule7FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_08: priority > 27. */
    boolean rule8Priority(Policy policy) {
        return policy.getPriority() > 27;
    }

    /** POLICY_09: term > 36. */
    boolean rule9Term(Policy policy) {
        return policy.getTerm() > 36;
    }

    /** POLICY_10: score < 29. */
    boolean rule10Score(Policy policy) {
        return policy.getScore() < 29;
    }

    /** POLICY_11: amount > 10000. */
    boolean rule11Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** POLICY_12: ratePercent < 15.35. */
    boolean rule12RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("15.35")) < 0;
    }

    /** POLICY_13: limitAmount >= 5000. */
    boolean rule13LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_14: attempts >= 40. */
    boolean rule14Attempts(Policy policy) {
        return policy.getAttempts() >= 40;
    }

    /** POLICY_15: feeAmount > 25000. */
    boolean rule15FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_16: priority < 18. */
    boolean rule16Priority(Policy policy) {
        return policy.getPriority() < 18;
    }

    /** POLICY_17: term > 38. */
    boolean rule17Term(Policy policy) {
        return policy.getTerm() > 38;
    }

    /** POLICY_18: score >= 27. */
    boolean rule18Score(Policy policy) {
        return policy.getScore() >= 27;
    }

    /** POLICY_19: amount < 500. */
    boolean rule19Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_20: ratePercent > 6.21. */
    boolean rule20RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("6.21")) > 0;
    }

    /** POLICY_21: limitAmount < 10000. */
    boolean rule21LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_22: attempts > 9. */
    boolean rule22Attempts(Policy policy) {
        return policy.getAttempts() > 9;
    }

    /** POLICY_23: feeAmount >= 10000. */
    boolean rule23FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_24: priority < 33. */
    boolean rule24Priority(Policy policy) {
        return policy.getPriority() < 33;
    }

    /** POLICY_25: term >= 2. */
    boolean rule25Term(Policy policy) {
        return policy.getTerm() >= 2;
    }

    /** POLICY_26: score >= 19. */
    boolean rule26Score(Policy policy) {
        return policy.getScore() >= 19;
    }

    /** POLICY_27: amount > 2500. */
    boolean rule27Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_28: ratePercent > 4.89. */
    boolean rule28RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("4.89")) > 0;
    }

    /** POLICY_29: limitAmount > 1000. */
    boolean rule29LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}
