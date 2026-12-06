package com.brackenholt.mortgages.gateway.service;

import com.brackenholt.mortgages.gateway.domain.Redemption;
import com.brackenholt.mortgages.gateway.repository.RedemptionRepository;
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
        if (rule1RatePercent(redemption)) {
            problems.add("REDEMP_01");
        }
        if (rule2Term(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3Score(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4Amount(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5Priority(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Attempts(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7LimitAmount(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8FeeAmount(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9RatePercent(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Term(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11Score(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12Amount(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13Priority(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Attempts(redemption)) {
            problems.add("REDEMP_14");
        }
        return problems;
    }

    /** REDEMP_01: ratePercent >= 11.09. */
    boolean rule1RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("11.09")) >= 0;
    }

    /** REDEMP_02: term < 21. */
    boolean rule2Term(Redemption redemption) {
        return redemption.getTerm() < 21;
    }

    /** REDEMP_03: score >= 15. */
    boolean rule3Score(Redemption redemption) {
        return redemption.getScore() >= 15;
    }

    /** REDEMP_04: amount < 5000. */
    boolean rule4Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_05: priority > 7. */
    boolean rule5Priority(Redemption redemption) {
        return redemption.getPriority() > 7;
    }

    /** REDEMP_06: attempts > 25. */
    boolean rule6Attempts(Redemption redemption) {
        return redemption.getAttempts() > 25;
    }

    /** REDEMP_07: limitAmount > 500. */
    boolean rule7LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_08: feeAmount >= 25000. */
    boolean rule8FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_09: ratePercent >= 1.78. */
    boolean rule9RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("1.78")) >= 0;
    }

    /** REDEMP_10: term < 13. */
    boolean rule10Term(Redemption redemption) {
        return redemption.getTerm() < 13;
    }

    /** REDEMP_11: score >= 10. */
    boolean rule11Score(Redemption redemption) {
        return redemption.getScore() >= 10;
    }

    /** REDEMP_12: amount >= 250. */
    boolean rule12Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_13: priority > 6. */
    boolean rule13Priority(Redemption redemption) {
        return redemption.getPriority() > 6;
    }

    /** REDEMP_14: attempts > 36. */
    boolean rule14Attempts(Redemption redemption) {
        return redemption.getAttempts() > 36;
    }
}
