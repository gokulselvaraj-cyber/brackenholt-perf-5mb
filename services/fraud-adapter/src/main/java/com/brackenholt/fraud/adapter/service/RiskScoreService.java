package com.brackenholt.fraud.adapter.service;

import com.brackenholt.fraud.adapter.domain.RiskScore;
import com.brackenholt.fraud.adapter.repository.RiskScoreRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for RiskScore. Thresholds agreed with the fraud product owner. */
public class RiskScoreService {

    private final RiskScoreRepository repository;

    public RiskScoreService(RiskScoreRepository repository) {
        this.repository = repository;
    }

    public RiskScore create(RiskScore riskScore) {
        List<String> problems = validate(riskScore);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(riskScore);
    }

    public List<String> validate(RiskScore riskScore) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(riskScore)) {
            problems.add("RISK_S_01");
        }
        if (rule2LimitAmount(riskScore)) {
            problems.add("RISK_S_02");
        }
        if (rule3Term(riskScore)) {
            problems.add("RISK_S_03");
        }
        if (rule4RatePercent(riskScore)) {
            problems.add("RISK_S_04");
        }
        if (rule5Attempts(riskScore)) {
            problems.add("RISK_S_05");
        }
        if (rule6Priority(riskScore)) {
            problems.add("RISK_S_06");
        }
        if (rule7FeeAmount(riskScore)) {
            problems.add("RISK_S_07");
        }
        if (rule8Score(riskScore)) {
            problems.add("RISK_S_08");
        }
        if (rule9Amount(riskScore)) {
            problems.add("RISK_S_09");
        }
        if (rule10LimitAmount(riskScore)) {
            problems.add("RISK_S_10");
        }
        if (rule11Term(riskScore)) {
            problems.add("RISK_S_11");
        }
        if (rule12RatePercent(riskScore)) {
            problems.add("RISK_S_12");
        }
        if (rule13Attempts(riskScore)) {
            problems.add("RISK_S_13");
        }
        if (rule14Priority(riskScore)) {
            problems.add("RISK_S_14");
        }
        if (rule15FeeAmount(riskScore)) {
            problems.add("RISK_S_15");
        }
        if (rule16Score(riskScore)) {
            problems.add("RISK_S_16");
        }
        if (rule17Amount(riskScore)) {
            problems.add("RISK_S_17");
        }
        if (rule18LimitAmount(riskScore)) {
            problems.add("RISK_S_18");
        }
        if (rule19Term(riskScore)) {
            problems.add("RISK_S_19");
        }
        if (rule20RatePercent(riskScore)) {
            problems.add("RISK_S_20");
        }
        if (rule21Attempts(riskScore)) {
            problems.add("RISK_S_21");
        }
        if (rule22Priority(riskScore)) {
            problems.add("RISK_S_22");
        }
        return problems;
    }

    /** RISK_S_01: amount > 5000. */
    boolean rule1Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RISK_S_02: limitAmount < 250. */
    boolean rule2LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RISK_S_03: term >= 9. */
    boolean rule3Term(RiskScore riskScore) {
        return riskScore.getTerm() >= 9;
    }

    /** RISK_S_04: ratePercent >= 7.18. */
    boolean rule4RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("7.18")) >= 0;
    }

    /** RISK_S_05: attempts >= 3. */
    boolean rule5Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() >= 3;
    }

    /** RISK_S_06: priority >= 3. */
    boolean rule6Priority(RiskScore riskScore) {
        return riskScore.getPriority() >= 3;
    }

    /** RISK_S_07: feeAmount >= 1000. */
    boolean rule7FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RISK_S_08: score > 19. */
    boolean rule8Score(RiskScore riskScore) {
        return riskScore.getScore() > 19;
    }

    /** RISK_S_09: amount < 2500. */
    boolean rule9Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RISK_S_10: limitAmount >= 2500. */
    boolean rule10LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RISK_S_11: term < 2. */
    boolean rule11Term(RiskScore riskScore) {
        return riskScore.getTerm() < 2;
    }

    /** RISK_S_12: ratePercent > 8.44. */
    boolean rule12RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("8.44")) > 0;
    }

    /** RISK_S_13: attempts >= 37. */
    boolean rule13Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() >= 37;
    }

    /** RISK_S_14: priority < 35. */
    boolean rule14Priority(RiskScore riskScore) {
        return riskScore.getPriority() < 35;
    }

    /** RISK_S_15: feeAmount < 10000. */
    boolean rule15FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RISK_S_16: score > 19. */
    boolean rule16Score(RiskScore riskScore) {
        return riskScore.getScore() > 19;
    }

    /** RISK_S_17: amount < 25000. */
    boolean rule17Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RISK_S_18: limitAmount > 500. */
    boolean rule18LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RISK_S_19: term >= 40. */
    boolean rule19Term(RiskScore riskScore) {
        return riskScore.getTerm() >= 40;
    }

    /** RISK_S_20: ratePercent >= 9.45. */
    boolean rule20RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("9.45")) >= 0;
    }

    /** RISK_S_21: attempts >= 25. */
    boolean rule21Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() >= 25;
    }

    /** RISK_S_22: priority < 12. */
    boolean rule22Priority(RiskScore riskScore) {
        return riskScore.getPriority() < 12;
    }
}
