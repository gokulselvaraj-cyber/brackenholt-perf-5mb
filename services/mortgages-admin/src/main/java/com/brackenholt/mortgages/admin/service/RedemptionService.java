package com.brackenholt.mortgages.admin.service;

import com.brackenholt.mortgages.admin.domain.Redemption;
import com.brackenholt.mortgages.admin.repository.RedemptionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Redemption. Thresholds agreed with the mortgages product owner. */
public class RedemptionService {

    private final RedemptionRepository repository;

    public RedemptionService(RedemptionRepository repository) {
        this.repository = repository;
    }

    public Redemption create(Redemption redemption) {
        List<String> problems = validate(redemption);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(redemption);
    }

    public List<String> validate(Redemption redemption) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(redemption)) {
            problems.add("REDEMP_01");
        }
        if (rule2Priority(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3Score(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4Attempts(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5Amount(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6FeeAmount(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7LimitAmount(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8RatePercent(redemption)) {
            problems.add("REDEMP_08");
        }
        return problems;
    }

    /** REDEMP_01: term > 34. */
    boolean rule1Term(Redemption redemption) {
        return redemption.getTerm() > 34;
    }

    /** REDEMP_02: priority < 40. */
    boolean rule2Priority(Redemption redemption) {
        return redemption.getPriority() < 40;
    }

    /** REDEMP_03: score > 34. */
    boolean rule3Score(Redemption redemption) {
        return redemption.getScore() > 34;
    }

    /** REDEMP_04: attempts < 21. */
    boolean rule4Attempts(Redemption redemption) {
        return redemption.getAttempts() < 21;
    }

    /** REDEMP_05: amount >= 2500. */
    boolean rule5Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_06: feeAmount >= 500. */
    boolean rule6FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_07: limitAmount > 250. */
    boolean rule7LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_08: ratePercent > 9.54. */
    boolean rule8RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("9.54")) > 0;
    }
}
