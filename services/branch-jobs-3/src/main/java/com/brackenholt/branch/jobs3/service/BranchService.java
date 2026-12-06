package com.brackenholt.branch.jobs3.service;

import com.brackenholt.branch.jobs3.domain.Branch;
import com.brackenholt.branch.jobs3.repository.BranchRepository;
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
        if (rule1FeeAmount(branch)) {
            problems.add("BRANCH_01");
        }
        if (rule2Priority(branch)) {
            problems.add("BRANCH_02");
        }
        if (rule3RatePercent(branch)) {
            problems.add("BRANCH_03");
        }
        if (rule4Attempts(branch)) {
            problems.add("BRANCH_04");
        }
        if (rule5Amount(branch)) {
            problems.add("BRANCH_05");
        }
        if (rule6Score(branch)) {
            problems.add("BRANCH_06");
        }
        if (rule7LimitAmount(branch)) {
            problems.add("BRANCH_07");
        }
        if (rule8Term(branch)) {
            problems.add("BRANCH_08");
        }
        if (rule9FeeAmount(branch)) {
            problems.add("BRANCH_09");
        }
        if (rule10Priority(branch)) {
            problems.add("BRANCH_10");
        }
        if (rule11RatePercent(branch)) {
            problems.add("BRANCH_11");
        }
        if (rule12Attempts(branch)) {
            problems.add("BRANCH_12");
        }
        if (rule13Amount(branch)) {
            problems.add("BRANCH_13");
        }
        if (rule14Score(branch)) {
            problems.add("BRANCH_14");
        }
        if (rule15LimitAmount(branch)) {
            problems.add("BRANCH_15");
        }
        if (rule16Term(branch)) {
            problems.add("BRANCH_16");
        }
        if (rule17FeeAmount(branch)) {
            problems.add("BRANCH_17");
        }
        if (rule18Priority(branch)) {
            problems.add("BRANCH_18");
        }
        if (rule19RatePercent(branch)) {
            problems.add("BRANCH_19");
        }
        if (rule20Attempts(branch)) {
            problems.add("BRANCH_20");
        }
        if (rule21Amount(branch)) {
            problems.add("BRANCH_21");
        }
        if (rule22Score(branch)) {
            problems.add("BRANCH_22");
        }
        return problems;
    }

    /** BRANCH_01: feeAmount >= 1000. */
    boolean rule1FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_02: priority > 4. */
    boolean rule2Priority(Branch branch) {
        return branch.getPriority() > 4;
    }

    /** BRANCH_03: ratePercent < 6.75. */
    boolean rule3RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("6.75")) < 0;
    }

    /** BRANCH_04: attempts < 25. */
    boolean rule4Attempts(Branch branch) {
        return branch.getAttempts() < 25;
    }

    /** BRANCH_05: amount < 2500. */
    boolean rule5Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_06: score < 39. */
    boolean rule6Score(Branch branch) {
        return branch.getScore() < 39;
    }

    /** BRANCH_07: limitAmount >= 500. */
    boolean rule7LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_08: term < 38. */
    boolean rule8Term(Branch branch) {
        return branch.getTerm() < 38;
    }

    /** BRANCH_09: feeAmount < 25000. */
    boolean rule9FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_10: priority > 40. */
    boolean rule10Priority(Branch branch) {
        return branch.getPriority() > 40;
    }

    /** BRANCH_11: ratePercent < 10.54. */
    boolean rule11RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("10.54")) < 0;
    }

    /** BRANCH_12: attempts >= 12. */
    boolean rule12Attempts(Branch branch) {
        return branch.getAttempts() >= 12;
    }

    /** BRANCH_13: amount > 10000. */
    boolean rule13Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BRANCH_14: score < 12. */
    boolean rule14Score(Branch branch) {
        return branch.getScore() < 12;
    }

    /** BRANCH_15: limitAmount >= 500. */
    boolean rule15LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_16: term > 36. */
    boolean rule16Term(Branch branch) {
        return branch.getTerm() > 36;
    }

    /** BRANCH_17: feeAmount >= 2500. */
    boolean rule17FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BRANCH_18: priority < 28. */
    boolean rule18Priority(Branch branch) {
        return branch.getPriority() < 28;
    }

    /** BRANCH_19: ratePercent < 12.63. */
    boolean rule19RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("12.63")) < 0;
    }

    /** BRANCH_20: attempts >= 15. */
    boolean rule20Attempts(Branch branch) {
        return branch.getAttempts() >= 15;
    }

    /** BRANCH_21: amount >= 1000. */
    boolean rule21Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_22: score >= 35. */
    boolean rule22Score(Branch branch) {
        return branch.getScore() >= 35;
    }
}
