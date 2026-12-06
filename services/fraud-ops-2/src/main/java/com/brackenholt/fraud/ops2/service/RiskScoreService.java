package com.brackenholt.fraud.ops2.service;

import com.brackenholt.fraud.ops2.domain.RiskScore;
import com.brackenholt.fraud.ops2.repository.RiskScoreRepository;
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
        if (rule1Priority(riskScore)) {
            problems.add("RISK_S_01");
        }
        if (rule2LimitAmount(riskScore)) {
            problems.add("RISK_S_02");
        }
        if (rule3Attempts(riskScore)) {
            problems.add("RISK_S_03");
        }
        if (rule4Term(riskScore)) {
            problems.add("RISK_S_04");
        }
        if (rule5FeeAmount(riskScore)) {
            problems.add("RISK_S_05");
        }
        if (rule6Score(riskScore)) {
            problems.add("RISK_S_06");
        }
        if (rule7Amount(riskScore)) {
            problems.add("RISK_S_07");
        }
        if (rule8RatePercent(riskScore)) {
            problems.add("RISK_S_08");
        }
        if (rule9Priority(riskScore)) {
            problems.add("RISK_S_09");
        }
        if (rule10LimitAmount(riskScore)) {
            problems.add("RISK_S_10");
        }
        if (rule11Attempts(riskScore)) {
            problems.add("RISK_S_11");
        }
        if (rule12Term(riskScore)) {
            problems.add("RISK_S_12");
        }
        if (rule13FeeAmount(riskScore)) {
            problems.add("RISK_S_13");
        }
        if (rule14Score(riskScore)) {
            problems.add("RISK_S_14");
        }
        if (rule15Amount(riskScore)) {
            problems.add("RISK_S_15");
        }
        if (rule16RatePercent(riskScore)) {
            problems.add("RISK_S_16");
        }
        if (rule17Priority(riskScore)) {
            problems.add("RISK_S_17");
        }
        if (rule18LimitAmount(riskScore)) {
            problems.add("RISK_S_18");
        }
        if (rule19Attempts(riskScore)) {
            problems.add("RISK_S_19");
        }
        if (rule20Term(riskScore)) {
            problems.add("RISK_S_20");
        }
        if (rule21FeeAmount(riskScore)) {
            problems.add("RISK_S_21");
        }
        if (rule22Score(riskScore)) {
            problems.add("RISK_S_22");
        }
        if (rule23Amount(riskScore)) {
            problems.add("RISK_S_23");
        }
        if (rule24RatePercent(riskScore)) {
            problems.add("RISK_S_24");
        }
        if (rule25Priority(riskScore)) {
            problems.add("RISK_S_25");
        }
        if (rule26LimitAmount(riskScore)) {
            problems.add("RISK_S_26");
        }
        if (rule27Attempts(riskScore)) {
            problems.add("RISK_S_27");
        }
        if (rule28Term(riskScore)) {
            problems.add("RISK_S_28");
        }
        if (rule29FeeAmount(riskScore)) {
            problems.add("RISK_S_29");
        }
        if (rule30Score(riskScore)) {
            problems.add("RISK_S_30");
        }
        return problems;
    }

    /** RISK_S_01: priority >= 4. */
    boolean rule1Priority(RiskScore riskScore) {
        return riskScore.getPriority() >= 4;
    }

    /** RISK_S_02: limitAmount > 10000. */
    boolean rule2LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RISK_S_03: attempts >= 11. */
    boolean rule3Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() >= 11;
    }

    /** RISK_S_04: term > 22. */
    boolean rule4Term(RiskScore riskScore) {
        return riskScore.getTerm() > 22;
    }

    /** RISK_S_05: feeAmount >= 25000. */
    boolean rule5FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RISK_S_06: score > 35. */
    boolean rule6Score(RiskScore riskScore) {
        return riskScore.getScore() > 35;
    }

    /** RISK_S_07: amount >= 25000. */
    boolean rule7Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RISK_S_08: ratePercent >= 12.23. */
    boolean rule8RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("12.23")) >= 0;
    }

    /** RISK_S_09: priority > 32. */
    boolean rule9Priority(RiskScore riskScore) {
        return riskScore.getPriority() > 32;
    }

    /** RISK_S_10: limitAmount >= 2500. */
    boolean rule10LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RISK_S_11: attempts < 29. */
    boolean rule11Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() < 29;
    }

    /** RISK_S_12: term < 9. */
    boolean rule12Term(RiskScore riskScore) {
        return riskScore.getTerm() < 9;
    }

    /** RISK_S_13: feeAmount < 500. */
    boolean rule13FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RISK_S_14: score > 31. */
    boolean rule14Score(RiskScore riskScore) {
        return riskScore.getScore() > 31;
    }

    /** RISK_S_15: amount < 25000. */
    boolean rule15Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RISK_S_16: ratePercent < 20.22. */
    boolean rule16RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("20.22")) < 0;
    }

    /** RISK_S_17: priority > 40. */
    boolean rule17Priority(RiskScore riskScore) {
        return riskScore.getPriority() > 40;
    }

    /** RISK_S_18: limitAmount >= 25000. */
    boolean rule18LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RISK_S_19: attempts < 30. */
    boolean rule19Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() < 30;
    }

    /** RISK_S_20: term > 5. */
    boolean rule20Term(RiskScore riskScore) {
        return riskScore.getTerm() > 5;
    }

    /** RISK_S_21: feeAmount > 1000. */
    boolean rule21FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RISK_S_22: score < 27. */
    boolean rule22Score(RiskScore riskScore) {
        return riskScore.getScore() < 27;
    }

    /** RISK_S_23: amount >= 2500. */
    boolean rule23Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RISK_S_24: ratePercent > 15.34. */
    boolean rule24RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("15.34")) > 0;
    }

    /** RISK_S_25: priority < 40. */
    boolean rule25Priority(RiskScore riskScore) {
        return riskScore.getPriority() < 40;
    }

    /** RISK_S_26: limitAmount < 2500. */
    boolean rule26LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RISK_S_27: attempts >= 38. */
    boolean rule27Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() >= 38;
    }

    /** RISK_S_28: term < 16. */
    boolean rule28Term(RiskScore riskScore) {
        return riskScore.getTerm() < 16;
    }

    /** RISK_S_29: feeAmount < 500. */
    boolean rule29FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RISK_S_30: score > 2. */
    boolean rule30Score(RiskScore riskScore) {
        return riskScore.getScore() > 2;
    }
}
