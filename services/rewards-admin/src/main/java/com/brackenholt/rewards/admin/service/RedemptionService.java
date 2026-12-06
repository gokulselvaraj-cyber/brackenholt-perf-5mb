package com.brackenholt.rewards.admin.service;

import com.brackenholt.rewards.admin.domain.Redemption;
import com.brackenholt.rewards.admin.repository.RedemptionRepository;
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
        if (rule1Amount(redemption)) {
            problems.add("REDEMP_01");
        }
        if (rule2RatePercent(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3LimitAmount(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4Priority(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5FeeAmount(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Term(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7Score(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8Attempts(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Amount(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10RatePercent(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11LimitAmount(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12Priority(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13FeeAmount(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Term(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15Score(redemption)) {
            problems.add("REDEMP_15");
        }
        return problems;
    }

    /** REDEMP_01: amount < 10000. */
    boolean rule1Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_02: ratePercent > 8.33. */
    boolean rule2RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("8.33")) > 0;
    }

    /** REDEMP_03: limitAmount < 10000. */
    boolean rule3LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_04: priority < 29. */
    boolean rule4Priority(Redemption redemption) {
        return redemption.getPriority() < 29;
    }

    /** REDEMP_05: feeAmount > 25000. */
    boolean rule5FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_06: term > 25. */
    boolean rule6Term(Redemption redemption) {
        return redemption.getTerm() > 25;
    }

    /** REDEMP_07: score >= 35. */
    boolean rule7Score(Redemption redemption) {
        return redemption.getScore() >= 35;
    }

    /** REDEMP_08: attempts >= 38. */
    boolean rule8Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 38;
    }

    /** REDEMP_09: amount > 250. */
    boolean rule9Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_10: ratePercent > 4.43. */
    boolean rule10RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("4.43")) > 0;
    }

    /** REDEMP_11: limitAmount > 10000. */
    boolean rule11LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_12: priority > 13. */
    boolean rule12Priority(Redemption redemption) {
        return redemption.getPriority() > 13;
    }

    /** REDEMP_13: feeAmount < 25000. */
    boolean rule13FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_14: term > 20. */
    boolean rule14Term(Redemption redemption) {
        return redemption.getTerm() > 20;
    }

    /** REDEMP_15: score > 8. */
    boolean rule15Score(Redemption redemption) {
        return redemption.getScore() > 8;
    }
}
