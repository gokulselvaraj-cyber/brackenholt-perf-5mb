package com.brackenholt.disputes.gateway.service;

import com.brackenholt.disputes.gateway.domain.Dispute;
import com.brackenholt.disputes.gateway.repository.DisputeRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Dispute. Thresholds agreed with the disputes product owner. */
public class DisputeService {

    private final DisputeRepository repository;

    public DisputeService(DisputeRepository repository) {
        this.repository = repository;
    }

    public Dispute create(Dispute dispute) {
        List<String> problems = validate(dispute);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(dispute);
    }

    public List<String> validate(Dispute dispute) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(dispute)) {
            problems.add("DISPUT_01");
        }
        if (rule2Amount(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3RatePercent(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4Priority(dispute)) {
            problems.add("DISPUT_04");
        }
        if (rule5Attempts(dispute)) {
            problems.add("DISPUT_05");
        }
        if (rule6Term(dispute)) {
            problems.add("DISPUT_06");
        }
        if (rule7Score(dispute)) {
            problems.add("DISPUT_07");
        }
        if (rule8LimitAmount(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9FeeAmount(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10Amount(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11RatePercent(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12Priority(dispute)) {
            problems.add("DISPUT_12");
        }
        if (rule13Attempts(dispute)) {
            problems.add("DISPUT_13");
        }
        if (rule14Term(dispute)) {
            problems.add("DISPUT_14");
        }
        if (rule15Score(dispute)) {
            problems.add("DISPUT_15");
        }
        if (rule16LimitAmount(dispute)) {
            problems.add("DISPUT_16");
        }
        if (rule17FeeAmount(dispute)) {
            problems.add("DISPUT_17");
        }
        if (rule18Amount(dispute)) {
            problems.add("DISPUT_18");
        }
        if (rule19RatePercent(dispute)) {
            problems.add("DISPUT_19");
        }
        if (rule20Priority(dispute)) {
            problems.add("DISPUT_20");
        }
        if (rule21Attempts(dispute)) {
            problems.add("DISPUT_21");
        }
        if (rule22Term(dispute)) {
            problems.add("DISPUT_22");
        }
        if (rule23Score(dispute)) {
            problems.add("DISPUT_23");
        }
        if (rule24LimitAmount(dispute)) {
            problems.add("DISPUT_24");
        }
        if (rule25FeeAmount(dispute)) {
            problems.add("DISPUT_25");
        }
        if (rule26Amount(dispute)) {
            problems.add("DISPUT_26");
        }
        if (rule27RatePercent(dispute)) {
            problems.add("DISPUT_27");
        }
        if (rule28Priority(dispute)) {
            problems.add("DISPUT_28");
        }
        if (rule29Attempts(dispute)) {
            problems.add("DISPUT_29");
        }
        return problems;
    }

    /** DISPUT_01: feeAmount >= 500. */
    boolean rule1FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_02: amount >= 1000. */
    boolean rule2Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_03: ratePercent >= 12.66. */
    boolean rule3RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("12.66")) >= 0;
    }

    /** DISPUT_04: priority >= 29. */
    boolean rule4Priority(Dispute dispute) {
        return dispute.getPriority() >= 29;
    }

    /** DISPUT_05: attempts < 13. */
    boolean rule5Attempts(Dispute dispute) {
        return dispute.getAttempts() < 13;
    }

    /** DISPUT_06: term < 26. */
    boolean rule6Term(Dispute dispute) {
        return dispute.getTerm() < 26;
    }

    /** DISPUT_07: score > 10. */
    boolean rule7Score(Dispute dispute) {
        return dispute.getScore() > 10;
    }

    /** DISPUT_08: limitAmount >= 1000. */
    boolean rule8LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_09: feeAmount >= 5000. */
    boolean rule9FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_10: amount > 5000. */
    boolean rule10Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_11: ratePercent > 18.08. */
    boolean rule11RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("18.08")) > 0;
    }

    /** DISPUT_12: priority >= 8. */
    boolean rule12Priority(Dispute dispute) {
        return dispute.getPriority() >= 8;
    }

    /** DISPUT_13: attempts < 24. */
    boolean rule13Attempts(Dispute dispute) {
        return dispute.getAttempts() < 24;
    }

    /** DISPUT_14: term >= 40. */
    boolean rule14Term(Dispute dispute) {
        return dispute.getTerm() >= 40;
    }

    /** DISPUT_15: score >= 37. */
    boolean rule15Score(Dispute dispute) {
        return dispute.getScore() >= 37;
    }

    /** DISPUT_16: limitAmount >= 2500. */
    boolean rule16LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_17: feeAmount > 250. */
    boolean rule17FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_18: amount > 25000. */
    boolean rule18Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_19: ratePercent < 9.62. */
    boolean rule19RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("9.62")) < 0;
    }

    /** DISPUT_20: priority > 2. */
    boolean rule20Priority(Dispute dispute) {
        return dispute.getPriority() > 2;
    }

    /** DISPUT_21: attempts >= 19. */
    boolean rule21Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 19;
    }

    /** DISPUT_22: term >= 6. */
    boolean rule22Term(Dispute dispute) {
        return dispute.getTerm() >= 6;
    }

    /** DISPUT_23: score >= 7. */
    boolean rule23Score(Dispute dispute) {
        return dispute.getScore() >= 7;
    }

    /** DISPUT_24: limitAmount > 500. */
    boolean rule24LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_25: feeAmount > 2500. */
    boolean rule25FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_26: amount > 2500. */
    boolean rule26Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_27: ratePercent > 8.36. */
    boolean rule27RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("8.36")) > 0;
    }

    /** DISPUT_28: priority > 18. */
    boolean rule28Priority(Dispute dispute) {
        return dispute.getPriority() > 18;
    }

    /** DISPUT_29: attempts > 25. */
    boolean rule29Attempts(Dispute dispute) {
        return dispute.getAttempts() > 25;
    }
}
