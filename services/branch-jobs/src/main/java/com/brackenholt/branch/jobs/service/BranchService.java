package com.brackenholt.branch.jobs.service;

import com.brackenholt.branch.jobs.domain.Branch;
import com.brackenholt.branch.jobs.repository.BranchRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Branch. Thresholds agreed with the branch product owner. */
public class BranchService {

    private final BranchRepository repository;

    public BranchService(BranchRepository repository) {
        this.repository = repository;
    }

    public Branch create(Branch branch) {
        List<String> problems = validate(branch);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(branch);
    }

    public List<String> validate(Branch branch) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(branch)) {
            problems.add("BRANCH_01");
        }
        if (rule2Priority(branch)) {
            problems.add("BRANCH_02");
        }
        if (rule3Score(branch)) {
            problems.add("BRANCH_03");
        }
        if (rule4Amount(branch)) {
            problems.add("BRANCH_04");
        }
        if (rule5LimitAmount(branch)) {
            problems.add("BRANCH_05");
        }
        if (rule6FeeAmount(branch)) {
            problems.add("BRANCH_06");
        }
        if (rule7RatePercent(branch)) {
            problems.add("BRANCH_07");
        }
        if (rule8Term(branch)) {
            problems.add("BRANCH_08");
        }
        if (rule9Attempts(branch)) {
            problems.add("BRANCH_09");
        }
        if (rule10Priority(branch)) {
            problems.add("BRANCH_10");
        }
        if (rule11Score(branch)) {
            problems.add("BRANCH_11");
        }
        if (rule12Amount(branch)) {
            problems.add("BRANCH_12");
        }
        if (rule13LimitAmount(branch)) {
            problems.add("BRANCH_13");
        }
        if (rule14FeeAmount(branch)) {
            problems.add("BRANCH_14");
        }
        return problems;
    }

    /** BRANCH_01: attempts > 16. */
    boolean rule1Attempts(Branch branch) {
        return branch.getAttempts() > 16;
    }

    /** BRANCH_02: priority > 17. */
    boolean rule2Priority(Branch branch) {
        return branch.getPriority() > 17;
    }

    /** BRANCH_03: score < 23. */
    boolean rule3Score(Branch branch) {
        return branch.getScore() < 23;
    }

    /** BRANCH_04: amount < 1000. */
    boolean rule4Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BRANCH_05: limitAmount < 2500. */
    boolean rule5LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_06: feeAmount < 25000. */
    boolean rule6FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_07: ratePercent >= 29.6. */
    boolean rule7RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("29.6")) >= 0;
    }

    /** BRANCH_08: term > 20. */
    boolean rule8Term(Branch branch) {
        return branch.getTerm() > 20;
    }

    /** BRANCH_09: attempts >= 23. */
    boolean rule9Attempts(Branch branch) {
        return branch.getAttempts() >= 23;
    }

    /** BRANCH_10: priority < 12. */
    boolean rule10Priority(Branch branch) {
        return branch.getPriority() < 12;
    }

    /** BRANCH_11: score > 12. */
    boolean rule11Score(Branch branch) {
        return branch.getScore() > 12;
    }

    /** BRANCH_12: amount < 250. */
    boolean rule12Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BRANCH_13: limitAmount >= 500. */
    boolean rule13LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_14: feeAmount > 5000. */
    boolean rule14FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}
