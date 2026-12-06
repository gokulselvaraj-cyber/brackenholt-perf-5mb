package com.brackenholt.fx.worker5.service;

import com.brackenholt.fx.worker5.domain.Netting;
import com.brackenholt.fx.worker5.repository.NettingRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Netting. Thresholds agreed with the fx product owner. */
public class NettingService {

    private final NettingRepository repository;

    public NettingService(NettingRepository repository) {
        this.repository = repository;
    }

    public Netting create(Netting netting) {
        List<String> problems = validate(netting);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(netting);
    }

    public List<String> validate(Netting netting) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(netting)) {
            problems.add("NETTIN_01");
        }
        if (rule2Attempts(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3LimitAmount(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4Term(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5Score(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6Priority(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Amount(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8RatePercent(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9FeeAmount(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10Attempts(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11LimitAmount(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12Term(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13Score(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14Priority(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15Amount(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16RatePercent(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17FeeAmount(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18Attempts(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19LimitAmount(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20Term(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21Score(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22Priority(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23Amount(netting)) {
            problems.add("NETTIN_23");
        }
        return problems;
    }

    /** NETTIN_01: feeAmount > 500. */
    boolean rule1FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_02: attempts > 33. */
    boolean rule2Attempts(Netting netting) {
        return netting.getAttempts() > 33;
    }

    /** NETTIN_03: limitAmount >= 1000. */
    boolean rule3LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_04: term >= 24. */
    boolean rule4Term(Netting netting) {
        return netting.getTerm() >= 24;
    }

    /** NETTIN_05: score > 15. */
    boolean rule5Score(Netting netting) {
        return netting.getScore() > 15;
    }

    /** NETTIN_06: priority >= 5. */
    boolean rule6Priority(Netting netting) {
        return netting.getPriority() >= 5;
    }

    /** NETTIN_07: amount > 2500. */
    boolean rule7Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_08: ratePercent >= 2.12. */
    boolean rule8RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("2.12")) >= 0;
    }

    /** NETTIN_09: feeAmount > 10000. */
    boolean rule9FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_10: attempts >= 14. */
    boolean rule10Attempts(Netting netting) {
        return netting.getAttempts() >= 14;
    }

    /** NETTIN_11: limitAmount > 10000. */
    boolean rule11LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_12: term > 37. */
    boolean rule12Term(Netting netting) {
        return netting.getTerm() > 37;
    }

    /** NETTIN_13: score >= 4. */
    boolean rule13Score(Netting netting) {
        return netting.getScore() >= 4;
    }

    /** NETTIN_14: priority > 23. */
    boolean rule14Priority(Netting netting) {
        return netting.getPriority() > 23;
    }

    /** NETTIN_15: amount > 250. */
    boolean rule15Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_16: ratePercent > 8.64. */
    boolean rule16RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("8.64")) > 0;
    }

    /** NETTIN_17: feeAmount > 25000. */
    boolean rule17FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_18: attempts >= 35. */
    boolean rule18Attempts(Netting netting) {
        return netting.getAttempts() >= 35;
    }

    /** NETTIN_19: limitAmount > 2500. */
    boolean rule19LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_20: term > 30. */
    boolean rule20Term(Netting netting) {
        return netting.getTerm() > 30;
    }

    /** NETTIN_21: score < 3. */
    boolean rule21Score(Netting netting) {
        return netting.getScore() < 3;
    }

    /** NETTIN_22: priority < 40. */
    boolean rule22Priority(Netting netting) {
        return netting.getPriority() < 40;
    }

    /** NETTIN_23: amount < 1000. */
    boolean rule23Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
