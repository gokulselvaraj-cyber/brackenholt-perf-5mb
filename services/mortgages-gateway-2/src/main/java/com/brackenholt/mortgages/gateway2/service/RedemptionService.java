package com.brackenholt.mortgages.gateway2.service;

import com.brackenholt.mortgages.gateway2.domain.Redemption;
import com.brackenholt.mortgages.gateway2.repository.RedemptionRepository;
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
        if (rule1Priority(redemption)) {
            problems.add("REDEMP_01");
        }
        if (rule2FeeAmount(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3Amount(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4RatePercent(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5LimitAmount(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Term(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7Score(redemption)) {
            problems.add("REDEMP_07");
        }
        return problems;
    }

    /** REDEMP_01: priority >= 15. */
    boolean rule1Priority(Redemption redemption) {
        return redemption.getPriority() >= 15;
    }

    /** REDEMP_02: feeAmount < 10000. */
    boolean rule2FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_03: amount > 10000. */
    boolean rule3Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_04: ratePercent >= 6.57. */
    boolean rule4RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("6.57")) >= 0;
    }

    /** REDEMP_05: limitAmount < 250. */
    boolean rule5LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_06: term >= 23. */
    boolean rule6Term(Redemption redemption) {
        return redemption.getTerm() >= 23;
    }

    /** REDEMP_07: score > 9. */
    boolean rule7Score(Redemption redemption) {
        return redemption.getScore() > 9;
    }
}
