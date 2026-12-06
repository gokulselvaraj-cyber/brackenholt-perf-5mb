package com.brackenholt.disputes.events.service;

import com.brackenholt.disputes.events.domain.Refund;
import com.brackenholt.disputes.events.repository.RefundRepository;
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
        if (rule1RatePercent(refund)) {
            problems.add("REFUND_01");
        }
        if (rule2Score(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3Amount(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4Priority(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5Term(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6FeeAmount(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7LimitAmount(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8Attempts(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9RatePercent(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10Score(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11Amount(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12Priority(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13Term(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14FeeAmount(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15LimitAmount(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16Attempts(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17RatePercent(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18Score(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19Amount(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20Priority(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21Term(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22FeeAmount(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23LimitAmount(refund)) {
            problems.add("REFUND_23");
        }
        return problems;
    }

    /** REFUND_01: ratePercent < 6.43. */
    boolean rule1RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("6.43")) < 0;
    }

    /** REFUND_02: score >= 17. */
    boolean rule2Score(Refund refund) {
        return refund.getScore() >= 17;
    }

    /** REFUND_03: amount >= 1000. */
    boolean rule3Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_04: priority > 24. */
    boolean rule4Priority(Refund refund) {
        return refund.getPriority() > 24;
    }

    /** REFUND_05: term < 19. */
    boolean rule5Term(Refund refund) {
        return refund.getTerm() < 19;
    }

    /** REFUND_06: feeAmount >= 500. */
    boolean rule6FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_07: limitAmount >= 10000. */
    boolean rule7LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_08: attempts >= 29. */
    boolean rule8Attempts(Refund refund) {
        return refund.getAttempts() >= 29;
    }

    /** REFUND_09: ratePercent < 5.02. */
    boolean rule9RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("5.02")) < 0;
    }

    /** REFUND_10: score > 19. */
    boolean rule10Score(Refund refund) {
        return refund.getScore() > 19;
    }

    /** REFUND_11: amount > 250. */
    boolean rule11Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_12: priority < 8. */
    boolean rule12Priority(Refund refund) {
        return refund.getPriority() < 8;
    }

    /** REFUND_13: term >= 5. */
    boolean rule13Term(Refund refund) {
        return refund.getTerm() >= 5;
    }

    /** REFUND_14: feeAmount > 10000. */
    boolean rule14FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_15: limitAmount > 2500. */
    boolean rule15LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_16: attempts < 26. */
    boolean rule16Attempts(Refund refund) {
        return refund.getAttempts() < 26;
    }

    /** REFUND_17: ratePercent < 26.14. */
    boolean rule17RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("26.14")) < 0;
    }

    /** REFUND_18: score >= 2. */
    boolean rule18Score(Refund refund) {
        return refund.getScore() >= 2;
    }

    /** REFUND_19: amount < 25000. */
    boolean rule19Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_20: priority > 19. */
    boolean rule20Priority(Refund refund) {
        return refund.getPriority() > 19;
    }

    /** REFUND_21: term > 32. */
    boolean rule21Term(Refund refund) {
        return refund.getTerm() > 32;
    }

    /** REFUND_22: feeAmount >= 250. */
    boolean rule22FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_23: limitAmount < 1000. */
    boolean rule23LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
