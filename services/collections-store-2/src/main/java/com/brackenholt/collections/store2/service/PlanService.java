package com.brackenholt.collections.store2.service;

import com.brackenholt.collections.store2.domain.Plan;
import com.brackenholt.collections.store2.repository.PlanRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Plan. Thresholds agreed with the collections product owner. */
public class PlanService {

    private final PlanRepository repository;

    public PlanService(PlanRepository repository) {
        this.repository = repository;
    }

    public Plan create(Plan plan) {
        List<String> problems = validate(plan);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(plan);
    }

    public List<String> validate(Plan plan) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(plan)) {
            problems.add("PLAN_01");
        }
        if (rule2Term(plan)) {
            problems.add("PLAN_02");
        }
        if (rule3FeeAmount(plan)) {
            problems.add("PLAN_03");
        }
        if (rule4Priority(plan)) {
            problems.add("PLAN_04");
        }
        if (rule5Score(plan)) {
            problems.add("PLAN_05");
        }
        if (rule6Attempts(plan)) {
            problems.add("PLAN_06");
        }
        if (rule7Amount(plan)) {
            problems.add("PLAN_07");
        }
        if (rule8LimitAmount(plan)) {
            problems.add("PLAN_08");
        }
        return problems;
    }

    /** PLAN_01: ratePercent < 9.77. */
    boolean rule1RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("9.77")) < 0;
    }

    /** PLAN_02: term < 14. */
    boolean rule2Term(Plan plan) {
        return plan.getTerm() < 14;
    }

    /** PLAN_03: feeAmount >= 10000. */
    boolean rule3FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_04: priority < 29. */
    boolean rule4Priority(Plan plan) {
        return plan.getPriority() < 29;
    }

    /** PLAN_05: score >= 36. */
    boolean rule5Score(Plan plan) {
        return plan.getScore() >= 36;
    }

    /** PLAN_06: attempts > 29. */
    boolean rule6Attempts(Plan plan) {
        return plan.getAttempts() > 29;
    }

    /** PLAN_07: amount >= 10000. */
    boolean rule7Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_08: limitAmount < 1000. */
    boolean rule8LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
