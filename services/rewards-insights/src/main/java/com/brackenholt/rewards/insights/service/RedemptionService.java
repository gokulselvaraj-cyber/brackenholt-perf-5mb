package com.brackenholt.rewards.insights.service;

import com.brackenholt.rewards.insights.domain.Redemption;
import com.brackenholt.rewards.insights.repository.RedemptionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Redemption. Thresholds agreed with the rewards product owner. */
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
        if (rule4Priority(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5LimitAmount(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Attempts(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7Amount(redemption)) {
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
        if (rule12Priority(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13LimitAmount(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Attempts(redemption)) {
            problems.add("REDEMP_14");
        }
        return problems;
    }

    /** REDEMP_01: ratePercent < 5.5. */
    boolean rule1RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.5")) < 0;
    }

    /** REDEMP_02: term >= 24. */
    boolean rule2Term(Redemption redemption) {
        return redemption.getTerm() >= 24;
    }

    /** REDEMP_03: score < 13. */
    boolean rule3Score(Redemption redemption) {
        return redemption.getScore() < 13;
    }

    /** REDEMP_04: priority > 23. */
    boolean rule4Priority(Redemption redemption) {
        return redemption.getPriority() > 23;
    }

    /** REDEMP_05: limitAmount < 5000. */
    boolean rule5LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_06: attempts >= 36. */
    boolean rule6Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 36;
    }

    /** REDEMP_07: amount < 500. */
    boolean rule7Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_08: feeAmount >= 250. */
    boolean rule8FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_09: ratePercent > 26.27. */
    boolean rule9RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("26.27")) > 0;
    }

    /** REDEMP_10: term >= 36. */
    boolean rule10Term(Redemption redemption) {
        return redemption.getTerm() >= 36;
    }

    /** REDEMP_11: score >= 18. */
    boolean rule11Score(Redemption redemption) {
        return redemption.getScore() >= 18;
    }

    /** REDEMP_12: priority > 19. */
    boolean rule12Priority(Redemption redemption) {
        return redemption.getPriority() > 19;
    }

    /** REDEMP_13: limitAmount < 10000. */
    boolean rule13LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_14: attempts >= 16. */
    boolean rule14Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 16;
    }
}
