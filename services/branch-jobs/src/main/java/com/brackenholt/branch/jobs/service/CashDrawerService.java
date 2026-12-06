package com.brackenholt.branch.jobs.service;

import com.brackenholt.branch.jobs.domain.CashDrawer;
import com.brackenholt.branch.jobs.repository.CashDrawerRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CashDrawer. Thresholds agreed with the branch product owner. */
public class CashDrawerService {

    private final CashDrawerRepository repository;

    public CashDrawerService(CashDrawerRepository repository) {
        this.repository = repository;
    }

    public CashDrawer create(CashDrawer cashDrawer) {
        List<String> problems = validate(cashDrawer);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cashDrawer);
    }

    public List<String> validate(CashDrawer cashDrawer) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(cashDrawer)) {
            problems.add("CASH_D_01");
        }
        if (rule2FeeAmount(cashDrawer)) {
            problems.add("CASH_D_02");
        }
        if (rule3LimitAmount(cashDrawer)) {
            problems.add("CASH_D_03");
        }
        if (rule4Term(cashDrawer)) {
            problems.add("CASH_D_04");
        }
        if (rule5Score(cashDrawer)) {
            problems.add("CASH_D_05");
        }
        if (rule6Amount(cashDrawer)) {
            problems.add("CASH_D_06");
        }
        if (rule7Priority(cashDrawer)) {
            problems.add("CASH_D_07");
        }
        if (rule8RatePercent(cashDrawer)) {
            problems.add("CASH_D_08");
        }
        if (rule9Attempts(cashDrawer)) {
            problems.add("CASH_D_09");
        }
        if (rule10FeeAmount(cashDrawer)) {
            problems.add("CASH_D_10");
        }
        if (rule11LimitAmount(cashDrawer)) {
            problems.add("CASH_D_11");
        }
        if (rule12Term(cashDrawer)) {
            problems.add("CASH_D_12");
        }
        if (rule13Score(cashDrawer)) {
            problems.add("CASH_D_13");
        }
        if (rule14Amount(cashDrawer)) {
            problems.add("CASH_D_14");
        }
        if (rule15Priority(cashDrawer)) {
            problems.add("CASH_D_15");
        }
        if (rule16RatePercent(cashDrawer)) {
            problems.add("CASH_D_16");
        }
        if (rule17Attempts(cashDrawer)) {
            problems.add("CASH_D_17");
        }
        if (rule18FeeAmount(cashDrawer)) {
            problems.add("CASH_D_18");
        }
        if (rule19LimitAmount(cashDrawer)) {
            problems.add("CASH_D_19");
        }
        if (rule20Term(cashDrawer)) {
            problems.add("CASH_D_20");
        }
        if (rule21Score(cashDrawer)) {
            problems.add("CASH_D_21");
        }
        if (rule22Amount(cashDrawer)) {
            problems.add("CASH_D_22");
        }
        if (rule23Priority(cashDrawer)) {
            problems.add("CASH_D_23");
        }
        if (rule24RatePercent(cashDrawer)) {
            problems.add("CASH_D_24");
        }
        if (rule25Attempts(cashDrawer)) {
            problems.add("CASH_D_25");
        }
        if (rule26FeeAmount(cashDrawer)) {
            problems.add("CASH_D_26");
        }
        if (rule27LimitAmount(cashDrawer)) {
            problems.add("CASH_D_27");
        }
        if (rule28Term(cashDrawer)) {
            problems.add("CASH_D_28");
        }
        if (rule29Score(cashDrawer)) {
            problems.add("CASH_D_29");
        }
        return problems;
    }

    /** CASH_D_01: attempts < 20. */
    boolean rule1Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 20;
    }

    /** CASH_D_02: feeAmount >= 500. */
    boolean rule2FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_03: limitAmount > 500. */
    boolean rule3LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_D_04: term > 17. */
    boolean rule4Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 17;
    }

    /** CASH_D_05: score > 16. */
    boolean rule5Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 16;
    }

    /** CASH_D_06: amount > 5000. */
    boolean rule6Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_D_07: priority >= 21. */
    boolean rule7Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() >= 21;
    }

    /** CASH_D_08: ratePercent > 14.63. */
    boolean rule8RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("14.63")) > 0;
    }

    /** CASH_D_09: attempts < 23. */
    boolean rule9Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 23;
    }

    /** CASH_D_10: feeAmount > 2500. */
    boolean rule10FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_D_11: limitAmount >= 1000. */
    boolean rule11LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_12: term < 19. */
    boolean rule12Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 19;
    }

    /** CASH_D_13: score >= 17. */
    boolean rule13Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 17;
    }

    /** CASH_D_14: amount < 500. */
    boolean rule14Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_15: priority > 27. */
    boolean rule15Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 27;
    }

    /** CASH_D_16: ratePercent >= 19.18. */
    boolean rule16RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("19.18")) >= 0;
    }

    /** CASH_D_17: attempts < 16. */
    boolean rule17Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 16;
    }

    /** CASH_D_18: feeAmount >= 1000. */
    boolean rule18FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_19: limitAmount < 250. */
    boolean rule19LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_D_20: term > 31. */
    boolean rule20Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() > 31;
    }

    /** CASH_D_21: score >= 3. */
    boolean rule21Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() >= 3;
    }

    /** CASH_D_22: amount < 25000. */
    boolean rule22Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_D_23: priority > 25. */
    boolean rule23Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 25;
    }

    /** CASH_D_24: ratePercent < 15.42. */
    boolean rule24RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("15.42")) < 0;
    }

    /** CASH_D_25: attempts < 4. */
    boolean rule25Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() < 4;
    }

    /** CASH_D_26: feeAmount >= 5000. */
    boolean rule26FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_D_27: limitAmount < 10000. */
    boolean rule27LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_28: term >= 23. */
    boolean rule28Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 23;
    }

    /** CASH_D_29: score < 5. */
    boolean rule29Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 5;
    }
}
