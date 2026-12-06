package com.brackenholt.insurance.portal.service;

import com.brackenholt.insurance.portal.domain.Claim;
import com.brackenholt.insurance.portal.repository.ClaimRepository;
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
        if (rule1Term(claim)) {
            problems.add("CLAIM_01");
        }
        if (rule2Amount(claim)) {
            problems.add("CLAIM_02");
        }
        if (rule3Attempts(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4Priority(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5Score(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6LimitAmount(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7FeeAmount(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8RatePercent(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9Term(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10Amount(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11Attempts(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12Priority(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13Score(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14LimitAmount(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15FeeAmount(claim)) {
            problems.add("CLAIM_15");
        }
        return problems;
    }

    /** CLAIM_01: term < 15. */
    boolean rule1Term(Claim claim) {
        return claim.getTerm() < 15;
    }

    /** CLAIM_02: amount > 10000. */
    boolean rule2Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_03: attempts < 36. */
    boolean rule3Attempts(Claim claim) {
        return claim.getAttempts() < 36;
    }

    /** CLAIM_04: priority > 5. */
    boolean rule4Priority(Claim claim) {
        return claim.getPriority() > 5;
    }

    /** CLAIM_05: score > 5. */
    boolean rule5Score(Claim claim) {
        return claim.getScore() > 5;
    }

    /** CLAIM_06: limitAmount >= 1000. */
    boolean rule6LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_07: feeAmount >= 2500. */
    boolean rule7FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_08: ratePercent >= 24.5. */
    boolean rule8RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("24.5")) >= 0;
    }

    /** CLAIM_09: term >= 2. */
    boolean rule9Term(Claim claim) {
        return claim.getTerm() >= 2;
    }

    /** CLAIM_10: amount < 5000. */
    boolean rule10Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_11: attempts >= 5. */
    boolean rule11Attempts(Claim claim) {
        return claim.getAttempts() >= 5;
    }

    /** CLAIM_12: priority < 3. */
    boolean rule12Priority(Claim claim) {
        return claim.getPriority() < 3;
    }

    /** CLAIM_13: score > 27. */
    boolean rule13Score(Claim claim) {
        return claim.getScore() > 27;
    }

    /** CLAIM_14: limitAmount >= 250. */
    boolean rule14LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_15: feeAmount < 25000. */
    boolean rule15FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}
