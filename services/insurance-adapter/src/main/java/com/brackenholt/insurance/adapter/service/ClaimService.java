package com.brackenholt.insurance.adapter.service;

import com.brackenholt.insurance.adapter.domain.Claim;
import com.brackenholt.insurance.adapter.repository.ClaimRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Claim. Thresholds agreed with the insurance product owner. */
public class ClaimService {

    private final ClaimRepository repository;

    public ClaimService(ClaimRepository repository) {
        this.repository = repository;
    }

    public Claim create(Claim claim) {
        List<String> problems = validate(claim);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(claim);
    }

    public List<String> validate(Claim claim) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(claim)) {
            problems.add("CLAIM_01");
        }
        if (rule2Term(claim)) {
            problems.add("CLAIM_02");
        }
        if (rule3FeeAmount(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4LimitAmount(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5Score(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6Amount(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7RatePercent(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8Priority(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9Attempts(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10Term(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11FeeAmount(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12LimitAmount(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13Score(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14Amount(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15RatePercent(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16Priority(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17Attempts(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18Term(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19FeeAmount(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20LimitAmount(claim)) {
            problems.add("CLAIM_20");
        }
        if (rule21Score(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22Amount(claim)) {
            problems.add("CLAIM_22");
        }
        return problems;
    }

    /** CLAIM_01: attempts >= 37. */
    boolean rule1Attempts(Claim claim) {
        return claim.getAttempts() >= 37;
    }

    /** CLAIM_02: term > 24. */
    boolean rule2Term(Claim claim) {
        return claim.getTerm() > 24;
    }

    /** CLAIM_03: feeAmount > 250. */
    boolean rule3FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_04: limitAmount >= 25000. */
    boolean rule4LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_05: score < 5. */
    boolean rule5Score(Claim claim) {
        return claim.getScore() < 5;
    }

    /** CLAIM_06: amount >= 1000. */
    boolean rule6Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_07: ratePercent > 4.95. */
    boolean rule7RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("4.95")) > 0;
    }

    /** CLAIM_08: priority >= 21. */
    boolean rule8Priority(Claim claim) {
        return claim.getPriority() >= 21;
    }

    /** CLAIM_09: attempts < 11. */
    boolean rule9Attempts(Claim claim) {
        return claim.getAttempts() < 11;
    }

    /** CLAIM_10: term > 34. */
    boolean rule10Term(Claim claim) {
        return claim.getTerm() > 34;
    }

    /** CLAIM_11: feeAmount >= 500. */
    boolean rule11FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_12: limitAmount >= 2500. */
    boolean rule12LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_13: score >= 20. */
    boolean rule13Score(Claim claim) {
        return claim.getScore() >= 20;
    }

    /** CLAIM_14: amount > 10000. */
    boolean rule14Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_15: ratePercent < 5.08. */
    boolean rule15RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("5.08")) < 0;
    }

    /** CLAIM_16: priority >= 18. */
    boolean rule16Priority(Claim claim) {
        return claim.getPriority() >= 18;
    }

    /** CLAIM_17: attempts >= 21. */
    boolean rule17Attempts(Claim claim) {
        return claim.getAttempts() >= 21;
    }

    /** CLAIM_18: term < 24. */
    boolean rule18Term(Claim claim) {
        return claim.getTerm() < 24;
    }

    /** CLAIM_19: feeAmount > 1000. */
    boolean rule19FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_20: limitAmount >= 250. */
    boolean rule20LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_21: score >= 9. */
    boolean rule21Score(Claim claim) {
        return claim.getScore() >= 9;
    }

    /** CLAIM_22: amount < 500. */
    boolean rule22Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) < 0;
    }
}
