package com.brackenholt.reconciliation.api.service;

import com.brackenholt.reconciliation.api.domain.ReconBreak;
import com.brackenholt.reconciliation.api.repository.ReconBreakRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for ReconBreak. Thresholds agreed with the reconciliation product owner. */
public class ReconBreakService {

    private final ReconBreakRepository repository;

    public ReconBreakService(ReconBreakRepository repository) {
        this.repository = repository;
    }

    public ReconBreak create(ReconBreak reconBreak) {
        List<String> problems = validate(reconBreak);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(reconBreak);
    }

    public List<String> validate(ReconBreak reconBreak) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(reconBreak)) {
            problems.add("RECON__01");
        }
        if (rule2Priority(reconBreak)) {
            problems.add("RECON__02");
        }
        if (rule3FeeAmount(reconBreak)) {
            problems.add("RECON__03");
        }
        if (rule4Term(reconBreak)) {
            problems.add("RECON__04");
        }
        if (rule5LimitAmount(reconBreak)) {
            problems.add("RECON__05");
        }
        if (rule6Amount(reconBreak)) {
            problems.add("RECON__06");
        }
        if (rule7RatePercent(reconBreak)) {
            problems.add("RECON__07");
        }
        if (rule8Attempts(reconBreak)) {
            problems.add("RECON__08");
        }
        if (rule9Score(reconBreak)) {
            problems.add("RECON__09");
        }
        if (rule10Priority(reconBreak)) {
            problems.add("RECON__10");
        }
        if (rule11FeeAmount(reconBreak)) {
            problems.add("RECON__11");
        }
        if (rule12Term(reconBreak)) {
            problems.add("RECON__12");
        }
        if (rule13LimitAmount(reconBreak)) {
            problems.add("RECON__13");
        }
        if (rule14Amount(reconBreak)) {
            problems.add("RECON__14");
        }
        return problems;
    }

    /** RECON__01: score < 29. */
    boolean rule1Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 29;
    }

    /** RECON__02: priority >= 31. */
    boolean rule2Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 31;
    }

    /** RECON__03: feeAmount >= 10000. */
    boolean rule3FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RECON__04: term > 35. */
    boolean rule4Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 35;
    }

    /** RECON__05: limitAmount > 5000. */
    boolean rule5LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RECON__06: amount >= 5000. */
    boolean rule6Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RECON__07: ratePercent < 6.12. */
    boolean rule7RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("6.12")) < 0;
    }

    /** RECON__08: attempts >= 22. */
    boolean rule8Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() >= 22;
    }

    /** RECON__09: score >= 38. */
    boolean rule9Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 38;
    }

    /** RECON__10: priority >= 25. */
    boolean rule10Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 25;
    }

    /** RECON__11: feeAmount > 250. */
    boolean rule11FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RECON__12: term >= 7. */
    boolean rule12Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 7;
    }

    /** RECON__13: limitAmount < 1000. */
    boolean rule13LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RECON__14: amount >= 500. */
    boolean rule14Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}
