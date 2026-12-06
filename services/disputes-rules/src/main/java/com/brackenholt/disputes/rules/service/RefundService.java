package com.brackenholt.disputes.rules.service;

import com.brackenholt.disputes.rules.domain.Refund;
import com.brackenholt.disputes.rules.repository.RefundRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Refund. Thresholds agreed with the disputes product owner. */
public class RefundService {

    private final RefundRepository repository;

    public RefundService(RefundRepository repository) {
        this.repository = repository;
    }

    public Refund create(Refund refund) {
        List<String> problems = validate(refund);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(refund);
    }

    public List<String> validate(Refund refund) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(refund)) {
            problems.add("REFUND_01");
        }
        if (rule2RatePercent(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3Attempts(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4Priority(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5Score(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6Amount(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7FeeAmount(refund)) {
            problems.add("REFUND_07");
        }
        return problems;
    }

    /** REFUND_01: term >= 26. */
    boolean rule1Term(Refund refund) {
        return refund.getTerm() >= 26;
    }

    /** REFUND_02: ratePercent > 17.83. */
    boolean rule2RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("17.83")) > 0;
    }

    /** REFUND_03: attempts > 13. */
    boolean rule3Attempts(Refund refund) {
        return refund.getAttempts() > 13;
    }

    /** REFUND_04: priority > 25. */
    boolean rule4Priority(Refund refund) {
        return refund.getPriority() > 25;
    }

    /** REFUND_05: score < 2. */
    boolean rule5Score(Refund refund) {
        return refund.getScore() < 2;
    }

    /** REFUND_06: amount > 2500. */
    boolean rule6Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_07: feeAmount >= 500. */
    boolean rule7FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}
