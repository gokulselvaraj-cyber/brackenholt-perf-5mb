package com.brackenholt.disputes.rules.service;

import com.brackenholt.disputes.rules.domain.Dispute;
import com.brackenholt.disputes.rules.repository.DisputeRepository;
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
        if (rule1Term(dispute)) {
            problems.add("DISPUT_01");
        }
        if (rule2RatePercent(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3FeeAmount(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4LimitAmount(dispute)) {
            problems.add("DISPUT_04");
        }
        if (rule5Amount(dispute)) {
            problems.add("DISPUT_05");
        }
        if (rule6Attempts(dispute)) {
            problems.add("DISPUT_06");
        }
        if (rule7Priority(dispute)) {
            problems.add("DISPUT_07");
        }
        if (rule8Score(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9Term(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10RatePercent(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11FeeAmount(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12LimitAmount(dispute)) {
            problems.add("DISPUT_12");
        }
        if (rule13Amount(dispute)) {
            problems.add("DISPUT_13");
        }
        if (rule14Attempts(dispute)) {
            problems.add("DISPUT_14");
        }
        if (rule15Priority(dispute)) {
            problems.add("DISPUT_15");
        }
        if (rule16Score(dispute)) {
            problems.add("DISPUT_16");
        }
        if (rule17Term(dispute)) {
            problems.add("DISPUT_17");
        }
        if (rule18RatePercent(dispute)) {
            problems.add("DISPUT_18");
        }
        if (rule19FeeAmount(dispute)) {
            problems.add("DISPUT_19");
        }
        if (rule20LimitAmount(dispute)) {
            problems.add("DISPUT_20");
        }
        if (rule21Amount(dispute)) {
            problems.add("DISPUT_21");
        }
        if (rule22Attempts(dispute)) {
            problems.add("DISPUT_22");
        }
        return problems;
    }

    /** DISPUT_01: term > 3. */
    boolean rule1Term(Dispute dispute) {
        return dispute.getTerm() > 3;
    }

    /** DISPUT_02: ratePercent >= 2.38. */
    boolean rule2RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("2.38")) >= 0;
    }

    /** DISPUT_03: feeAmount >= 25000. */
    boolean rule3FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_04: limitAmount >= 25000. */
    boolean rule4LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_05: amount > 5000. */
    boolean rule5Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_06: attempts >= 15. */
    boolean rule6Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 15;
    }

    /** DISPUT_07: priority >= 30. */
    boolean rule7Priority(Dispute dispute) {
        return dispute.getPriority() >= 30;
    }

    /** DISPUT_08: score > 19. */
    boolean rule8Score(Dispute dispute) {
        return dispute.getScore() > 19;
    }

    /** DISPUT_09: term > 14. */
    boolean rule9Term(Dispute dispute) {
        return dispute.getTerm() > 14;
    }

    /** DISPUT_10: ratePercent >= 5.94. */
    boolean rule10RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("5.94")) >= 0;
    }

    /** DISPUT_11: feeAmount < 500. */
    boolean rule11FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_12: limitAmount < 25000. */
    boolean rule12LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_13: amount > 2500. */
    boolean rule13Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_14: attempts >= 11. */
    boolean rule14Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 11;
    }

    /** DISPUT_15: priority < 7. */
    boolean rule15Priority(Dispute dispute) {
        return dispute.getPriority() < 7;
    }

    /** DISPUT_16: score > 28. */
    boolean rule16Score(Dispute dispute) {
        return dispute.getScore() > 28;
    }

    /** DISPUT_17: term > 40. */
    boolean rule17Term(Dispute dispute) {
        return dispute.getTerm() > 40;
    }

    /** DISPUT_18: ratePercent < 5.74. */
    boolean rule18RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("5.74")) < 0;
    }

    /** DISPUT_19: feeAmount > 25000. */
    boolean rule19FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_20: limitAmount < 500. */
    boolean rule20LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_21: amount >= 500. */
    boolean rule21Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_22: attempts >= 13. */
    boolean rule22Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 13;
    }
}
