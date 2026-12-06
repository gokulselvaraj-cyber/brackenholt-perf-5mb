package com.brackenholt.disputes.gateway.service;

import com.brackenholt.disputes.gateway.domain.Refund;
import com.brackenholt.disputes.gateway.repository.RefundRepository;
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
        if (rule1LimitAmount(refund)) {
            problems.add("REFUND_01");
        }
        if (rule2Term(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3Priority(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4RatePercent(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5Amount(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6FeeAmount(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7Attempts(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8Score(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9LimitAmount(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10Term(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11Priority(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12RatePercent(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13Amount(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14FeeAmount(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15Attempts(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16Score(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17LimitAmount(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18Term(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19Priority(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20RatePercent(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21Amount(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22FeeAmount(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23Attempts(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24Score(refund)) {
            problems.add("REFUND_24");
        }
        if (rule25LimitAmount(refund)) {
            problems.add("REFUND_25");
        }
        if (rule26Term(refund)) {
            problems.add("REFUND_26");
        }
        if (rule27Priority(refund)) {
            problems.add("REFUND_27");
        }
        if (rule28RatePercent(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29Amount(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30FeeAmount(refund)) {
            problems.add("REFUND_30");
        }
        return problems;
    }

    /** REFUND_01: limitAmount >= 5000. */
    boolean rule1LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_02: term < 5. */
    boolean rule2Term(Refund refund) {
        return refund.getTerm() < 5;
    }

    /** REFUND_03: priority < 10. */
    boolean rule3Priority(Refund refund) {
        return refund.getPriority() < 10;
    }

    /** REFUND_04: ratePercent < 9.94. */
    boolean rule4RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("9.94")) < 0;
    }

    /** REFUND_05: amount < 10000. */
    boolean rule5Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_06: feeAmount > 25000. */
    boolean rule6FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_07: attempts >= 39. */
    boolean rule7Attempts(Refund refund) {
        return refund.getAttempts() >= 39;
    }

    /** REFUND_08: score >= 12. */
    boolean rule8Score(Refund refund) {
        return refund.getScore() >= 12;
    }

    /** REFUND_09: limitAmount >= 25000. */
    boolean rule9LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_10: term > 24. */
    boolean rule10Term(Refund refund) {
        return refund.getTerm() > 24;
    }

    /** REFUND_11: priority < 38. */
    boolean rule11Priority(Refund refund) {
        return refund.getPriority() < 38;
    }

    /** REFUND_12: ratePercent < 19.7. */
    boolean rule12RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("19.7")) < 0;
    }

    /** REFUND_13: amount >= 500. */
    boolean rule13Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_14: feeAmount > 1000. */
    boolean rule14FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_15: attempts > 7. */
    boolean rule15Attempts(Refund refund) {
        return refund.getAttempts() > 7;
    }

    /** REFUND_16: score > 22. */
    boolean rule16Score(Refund refund) {
        return refund.getScore() > 22;
    }

    /** REFUND_17: limitAmount < 5000. */
    boolean rule17LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_18: term > 17. */
    boolean rule18Term(Refund refund) {
        return refund.getTerm() > 17;
    }

    /** REFUND_19: priority > 25. */
    boolean rule19Priority(Refund refund) {
        return refund.getPriority() > 25;
    }

    /** REFUND_20: ratePercent > 17.57. */
    boolean rule20RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("17.57")) > 0;
    }

    /** REFUND_21: amount > 10000. */
    boolean rule21Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_22: feeAmount >= 25000. */
    boolean rule22FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_23: attempts > 38. */
    boolean rule23Attempts(Refund refund) {
        return refund.getAttempts() > 38;
    }

    /** REFUND_24: score > 24. */
    boolean rule24Score(Refund refund) {
        return refund.getScore() > 24;
    }

    /** REFUND_25: limitAmount >= 25000. */
    boolean rule25LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_26: term >= 27. */
    boolean rule26Term(Refund refund) {
        return refund.getTerm() >= 27;
    }

    /** REFUND_27: priority > 5. */
    boolean rule27Priority(Refund refund) {
        return refund.getPriority() > 5;
    }

    /** REFUND_28: ratePercent < 1.93. */
    boolean rule28RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("1.93")) < 0;
    }

    /** REFUND_29: amount > 2500. */
    boolean rule29Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_30: feeAmount >= 5000. */
    boolean rule30FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }
}
