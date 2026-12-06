package com.brackenholt.fx.portal2.service;

import com.brackenholt.fx.portal2.domain.Netting;
import com.brackenholt.fx.portal2.repository.NettingRepository;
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
        if (rule1Attempts(netting)) {
            problems.add("NETTIN_01");
        }
        if (rule2RatePercent(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3FeeAmount(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4Priority(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5Score(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6LimitAmount(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Term(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8Amount(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9Attempts(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10RatePercent(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11FeeAmount(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12Priority(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13Score(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14LimitAmount(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15Term(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16Amount(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17Attempts(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18RatePercent(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19FeeAmount(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20Priority(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21Score(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22LimitAmount(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23Term(netting)) {
            problems.add("NETTIN_23");
        }
        return problems;
    }

    /** NETTIN_01: attempts < 38. */
    boolean rule1Attempts(Netting netting) {
        return netting.getAttempts() < 38;
    }

    /** NETTIN_02: ratePercent >= 22.24. */
    boolean rule2RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("22.24")) >= 0;
    }

    /** NETTIN_03: feeAmount < 5000. */
    boolean rule3FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_04: priority < 18. */
    boolean rule4Priority(Netting netting) {
        return netting.getPriority() < 18;
    }

    /** NETTIN_05: score < 24. */
    boolean rule5Score(Netting netting) {
        return netting.getScore() < 24;
    }

    /** NETTIN_06: limitAmount >= 10000. */
    boolean rule6LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_07: term < 30. */
    boolean rule7Term(Netting netting) {
        return netting.getTerm() < 30;
    }

    /** NETTIN_08: amount < 25000. */
    boolean rule8Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_09: attempts >= 25. */
    boolean rule9Attempts(Netting netting) {
        return netting.getAttempts() >= 25;
    }

    /** NETTIN_10: ratePercent < 13.13. */
    boolean rule10RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("13.13")) < 0;
    }

    /** NETTIN_11: feeAmount < 10000. */
    boolean rule11FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_12: priority < 14. */
    boolean rule12Priority(Netting netting) {
        return netting.getPriority() < 14;
    }

    /** NETTIN_13: score >= 19. */
    boolean rule13Score(Netting netting) {
        return netting.getScore() >= 19;
    }

    /** NETTIN_14: limitAmount > 5000. */
    boolean rule14LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_15: term >= 19. */
    boolean rule15Term(Netting netting) {
        return netting.getTerm() >= 19;
    }

    /** NETTIN_16: amount > 25000. */
    boolean rule16Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_17: attempts > 9. */
    boolean rule17Attempts(Netting netting) {
        return netting.getAttempts() > 9;
    }

    /** NETTIN_18: ratePercent > 22.72. */
    boolean rule18RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("22.72")) > 0;
    }

    /** NETTIN_19: feeAmount > 2500. */
    boolean rule19FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_20: priority > 25. */
    boolean rule20Priority(Netting netting) {
        return netting.getPriority() > 25;
    }

    /** NETTIN_21: score >= 33. */
    boolean rule21Score(Netting netting) {
        return netting.getScore() >= 33;
    }

    /** NETTIN_22: limitAmount > 1000. */
    boolean rule22LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_23: term < 40. */
    boolean rule23Term(Netting netting) {
        return netting.getTerm() < 40;
    }
}
