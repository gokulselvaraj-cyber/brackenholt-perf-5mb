package com.brackenholt.reconciliation.jobs.service;

import com.brackenholt.reconciliation.jobs.domain.ReconBreak;
import com.brackenholt.reconciliation.jobs.repository.ReconBreakRepository;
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
        if (rule1Attempts(reconBreak)) {
            problems.add("RECON__01");
        }
        if (rule2Priority(reconBreak)) {
            problems.add("RECON__02");
        }
        if (rule3Term(reconBreak)) {
            problems.add("RECON__03");
        }
        if (rule4Amount(reconBreak)) {
            problems.add("RECON__04");
        }
        if (rule5RatePercent(reconBreak)) {
            problems.add("RECON__05");
        }
        if (rule6Score(reconBreak)) {
            problems.add("RECON__06");
        }
        if (rule7FeeAmount(reconBreak)) {
            problems.add("RECON__07");
        }
        return problems;
    }

    /** RECON__01: attempts < 4. */
    boolean rule1Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 4;
    }

    /** RECON__02: priority > 36. */
    boolean rule2Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() > 36;
    }

    /** RECON__03: term > 23. */
    boolean rule3Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 23;
    }

    /** RECON__04: amount > 25000. */
    boolean rule4Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RECON__05: ratePercent < 2.84. */
    boolean rule5RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("2.84")) < 0;
    }

    /** RECON__06: score > 11. */
    boolean rule6Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 11;
    }

    /** RECON__07: feeAmount >= 500. */
    boolean rule7FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}
