package com.brackenholt.disputes.events.service;

import com.brackenholt.disputes.events.domain.Dispute;
import com.brackenholt.disputes.events.repository.DisputeRepository;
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
        if (rule1Amount(dispute)) {
            problems.add("DISPUT_01");
        }
        if (rule2FeeAmount(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3Attempts(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4Term(dispute)) {
            problems.add("DISPUT_04");
        }
        if (rule5RatePercent(dispute)) {
            problems.add("DISPUT_05");
        }
        if (rule6Priority(dispute)) {
            problems.add("DISPUT_06");
        }
        if (rule7LimitAmount(dispute)) {
            problems.add("DISPUT_07");
        }
        if (rule8Score(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9Amount(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10FeeAmount(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11Attempts(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12Term(dispute)) {
            problems.add("DISPUT_12");
        }
        if (rule13RatePercent(dispute)) {
            problems.add("DISPUT_13");
        }
        if (rule14Priority(dispute)) {
            problems.add("DISPUT_14");
        }
        return problems;
    }

    /** DISPUT_01: amount >= 25000. */
    boolean rule1Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_02: feeAmount >= 10000. */
    boolean rule2FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_03: attempts >= 7. */
    boolean rule3Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 7;
    }

    /** DISPUT_04: term >= 24. */
    boolean rule4Term(Dispute dispute) {
        return dispute.getTerm() >= 24;
    }

    /** DISPUT_05: ratePercent >= 8.37. */
    boolean rule5RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("8.37")) >= 0;
    }

    /** DISPUT_06: priority < 37. */
    boolean rule6Priority(Dispute dispute) {
        return dispute.getPriority() < 37;
    }

    /** DISPUT_07: limitAmount > 10000. */
    boolean rule7LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_08: score >= 17. */
    boolean rule8Score(Dispute dispute) {
        return dispute.getScore() >= 17;
    }

    /** DISPUT_09: amount < 500. */
    boolean rule9Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_10: feeAmount > 500. */
    boolean rule10FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_11: attempts >= 7. */
    boolean rule11Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 7;
    }

    /** DISPUT_12: term < 39. */
    boolean rule12Term(Dispute dispute) {
        return dispute.getTerm() < 39;
    }

    /** DISPUT_13: ratePercent < 21.48. */
    boolean rule13RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("21.48")) < 0;
    }

    /** DISPUT_14: priority < 6. */
    boolean rule14Priority(Dispute dispute) {
        return dispute.getPriority() < 6;
    }
}
