package com.brackenholt.branch.api.service;

import com.brackenholt.branch.api.domain.Branch;
import com.brackenholt.branch.api.repository.BranchRepository;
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
        if (rule1Amount(branch)) {
            problems.add("BRANCH_01");
        }
        if (rule2FeeAmount(branch)) {
            problems.add("BRANCH_02");
        }
        if (rule3Priority(branch)) {
            problems.add("BRANCH_03");
        }
        if (rule4Term(branch)) {
            problems.add("BRANCH_04");
        }
        if (rule5LimitAmount(branch)) {
            problems.add("BRANCH_05");
        }
        if (rule6Score(branch)) {
            problems.add("BRANCH_06");
        }
        if (rule7Attempts(branch)) {
            problems.add("BRANCH_07");
        }
        if (rule8RatePercent(branch)) {
            problems.add("BRANCH_08");
        }
        if (rule9Amount(branch)) {
            problems.add("BRANCH_09");
        }
        if (rule10FeeAmount(branch)) {
            problems.add("BRANCH_10");
        }
        if (rule11Priority(branch)) {
            problems.add("BRANCH_11");
        }
        if (rule12Term(branch)) {
            problems.add("BRANCH_12");
        }
        if (rule13LimitAmount(branch)) {
            problems.add("BRANCH_13");
        }
        if (rule14Score(branch)) {
            problems.add("BRANCH_14");
        }
        if (rule15Attempts(branch)) {
            problems.add("BRANCH_15");
        }
        if (rule16RatePercent(branch)) {
            problems.add("BRANCH_16");
        }
        if (rule17Amount(branch)) {
            problems.add("BRANCH_17");
        }
        if (rule18FeeAmount(branch)) {
            problems.add("BRANCH_18");
        }
        if (rule19Priority(branch)) {
            problems.add("BRANCH_19");
        }
        if (rule20Term(branch)) {
            problems.add("BRANCH_20");
        }
        if (rule21LimitAmount(branch)) {
            problems.add("BRANCH_21");
        }
        if (rule22Score(branch)) {
            problems.add("BRANCH_22");
        }
        if (rule23Attempts(branch)) {
            problems.add("BRANCH_23");
        }
        if (rule24RatePercent(branch)) {
            problems.add("BRANCH_24");
        }
        if (rule25Amount(branch)) {
            problems.add("BRANCH_25");
        }
        if (rule26FeeAmount(branch)) {
            problems.add("BRANCH_26");
        }
        if (rule27Priority(branch)) {
            problems.add("BRANCH_27");
        }
        if (rule28Term(branch)) {
            problems.add("BRANCH_28");
        }
        if (rule29LimitAmount(branch)) {
            problems.add("BRANCH_29");
        }
        return problems;
    }

    /** BRANCH_01: amount < 2500. */
    boolean rule1Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_02: feeAmount < 10000. */
    boolean rule2FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BRANCH_03: priority < 17. */
    boolean rule3Priority(Branch branch) {
        return branch.getPriority() < 17;
    }

    /** BRANCH_04: term >= 6. */
    boolean rule4Term(Branch branch) {
        return branch.getTerm() >= 6;
    }

    /** BRANCH_05: limitAmount > 5000. */
    boolean rule5LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BRANCH_06: score > 16. */
    boolean rule6Score(Branch branch) {
        return branch.getScore() > 16;
    }

    /** BRANCH_07: attempts >= 8. */
    boolean rule7Attempts(Branch branch) {
        return branch.getAttempts() >= 8;
    }

    /** BRANCH_08: ratePercent > 14.03. */
    boolean rule8RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("14.03")) > 0;
    }

    /** BRANCH_09: amount > 10000. */
    boolean rule9Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BRANCH_10: feeAmount >= 5000. */
    boolean rule10FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_11: priority >= 34. */
    boolean rule11Priority(Branch branch) {
        return branch.getPriority() >= 34;
    }

    /** BRANCH_12: term < 18. */
    boolean rule12Term(Branch branch) {
        return branch.getTerm() < 18;
    }

    /** BRANCH_13: limitAmount >= 2500. */
    boolean rule13LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BRANCH_14: score >= 33. */
    boolean rule14Score(Branch branch) {
        return branch.getScore() >= 33;
    }

    /** BRANCH_15: attempts < 40. */
    boolean rule15Attempts(Branch branch) {
        return branch.getAttempts() < 40;
    }

    /** BRANCH_16: ratePercent < 7.08. */
    boolean rule16RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("7.08")) < 0;
    }

    /** BRANCH_17: amount > 10000. */
    boolean rule17Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BRANCH_18: feeAmount < 2500. */
    boolean rule18FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_19: priority >= 26. */
    boolean rule19Priority(Branch branch) {
        return branch.getPriority() >= 26;
    }

    /** BRANCH_20: term >= 15. */
    boolean rule20Term(Branch branch) {
        return branch.getTerm() >= 15;
    }

    /** BRANCH_21: limitAmount < 2500. */
    boolean rule21LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_22: score >= 9. */
    boolean rule22Score(Branch branch) {
        return branch.getScore() >= 9;
    }

    /** BRANCH_23: attempts < 4. */
    boolean rule23Attempts(Branch branch) {
        return branch.getAttempts() < 4;
    }

    /** BRANCH_24: ratePercent > 8.85. */
    boolean rule24RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("8.85")) > 0;
    }

    /** BRANCH_25: amount >= 500. */
    boolean rule25Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_26: feeAmount < 1000. */
    boolean rule26FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BRANCH_27: priority > 37. */
    boolean rule27Priority(Branch branch) {
        return branch.getPriority() > 37;
    }

    /** BRANCH_28: term < 18. */
    boolean rule28Term(Branch branch) {
        return branch.getTerm() < 18;
    }

    /** BRANCH_29: limitAmount > 25000. */
    boolean rule29LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }
}
