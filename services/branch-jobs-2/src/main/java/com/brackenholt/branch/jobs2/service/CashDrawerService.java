package com.brackenholt.branch.jobs2.service;

import com.brackenholt.branch.jobs2.domain.CashDrawer;
import com.brackenholt.branch.jobs2.repository.CashDrawerRepository;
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
        if (rule1RatePercent(cashDrawer)) {
            problems.add("CASH_D_01");
        }
        if (rule2Score(cashDrawer)) {
            problems.add("CASH_D_02");
        }
        if (rule3Amount(cashDrawer)) {
            problems.add("CASH_D_03");
        }
        if (rule4FeeAmount(cashDrawer)) {
            problems.add("CASH_D_04");
        }
        if (rule5Priority(cashDrawer)) {
            problems.add("CASH_D_05");
        }
        if (rule6LimitAmount(cashDrawer)) {
            problems.add("CASH_D_06");
        }
        if (rule7Term(cashDrawer)) {
            problems.add("CASH_D_07");
        }
        if (rule8Attempts(cashDrawer)) {
            problems.add("CASH_D_08");
        }
        if (rule9RatePercent(cashDrawer)) {
            problems.add("CASH_D_09");
        }
        if (rule10Score(cashDrawer)) {
            problems.add("CASH_D_10");
        }
        if (rule11Amount(cashDrawer)) {
            problems.add("CASH_D_11");
        }
        if (rule12FeeAmount(cashDrawer)) {
            problems.add("CASH_D_12");
        }
        if (rule13Priority(cashDrawer)) {
            problems.add("CASH_D_13");
        }
        if (rule14LimitAmount(cashDrawer)) {
            problems.add("CASH_D_14");
        }
        if (rule15Term(cashDrawer)) {
            problems.add("CASH_D_15");
        }
        if (rule16Attempts(cashDrawer)) {
            problems.add("CASH_D_16");
        }
        if (rule17RatePercent(cashDrawer)) {
            problems.add("CASH_D_17");
        }
        if (rule18Score(cashDrawer)) {
            problems.add("CASH_D_18");
        }
        if (rule19Amount(cashDrawer)) {
            problems.add("CASH_D_19");
        }
        if (rule20FeeAmount(cashDrawer)) {
            problems.add("CASH_D_20");
        }
        if (rule21Priority(cashDrawer)) {
            problems.add("CASH_D_21");
        }
        if (rule22LimitAmount(cashDrawer)) {
            problems.add("CASH_D_22");
        }
        if (rule23Term(cashDrawer)) {
            problems.add("CASH_D_23");
        }
        if (rule24Attempts(cashDrawer)) {
            problems.add("CASH_D_24");
        }
        if (rule25RatePercent(cashDrawer)) {
            problems.add("CASH_D_25");
        }
        if (rule26Score(cashDrawer)) {
            problems.add("CASH_D_26");
        }
        if (rule27Amount(cashDrawer)) {
            problems.add("CASH_D_27");
        }
        if (rule28FeeAmount(cashDrawer)) {
            problems.add("CASH_D_28");
        }
        if (rule29Priority(cashDrawer)) {
            problems.add("CASH_D_29");
        }
        return problems;
    }

    /** CASH_D_01: ratePercent >= 5.12. */
    boolean rule1RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("5.12")) >= 0;
    }

    /** CASH_D_02: score < 34. */
    boolean rule2Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 34;
    }

    /** CASH_D_03: amount >= 500. */
    boolean rule3Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_D_04: feeAmount < 250. */
    boolean rule4FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_D_05: priority > 24. */
    boolean rule5Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 24;
    }

    /** CASH_D_06: limitAmount >= 25000. */
    boolean rule6LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_D_07: term < 23. */
    boolean rule7Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 23;
    }

    /** CASH_D_08: attempts >= 33. */
    boolean rule8Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 33;
    }

    /** CASH_D_09: ratePercent > 13.36. */
    boolean rule9RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("13.36")) > 0;
    }

    /** CASH_D_10: score < 10. */
    boolean rule10Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 10;
    }

    /** CASH_D_11: amount < 1000. */
    boolean rule11Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_D_12: feeAmount < 500. */
    boolean rule12FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_13: priority < 25. */
    boolean rule13Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 25;
    }

    /** CASH_D_14: limitAmount < 10000. */
    boolean rule14LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_D_15: term >= 21. */
    boolean rule15Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() >= 21;
    }

    /** CASH_D_16: attempts > 20. */
    boolean rule16Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() > 20;
    }

    /** CASH_D_17: ratePercent >= 28.41. */
    boolean rule17RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("28.41")) >= 0;
    }

    /** CASH_D_18: score < 19. */
    boolean rule18Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() < 19;
    }

    /** CASH_D_19: amount < 5000. */
    boolean rule19Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_D_20: feeAmount >= 10000. */
    boolean rule20FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_D_21: priority > 14. */
    boolean rule21Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() > 14;
    }

    /** CASH_D_22: limitAmount < 1000. */
    boolean rule22LimitAmount(CashDrawer cashDrawer) {
        return cashDrawer.getLimitAmount() != null && cashDrawer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_D_23: term < 29. */
    boolean rule23Term(CashDrawer cashDrawer) {
        return cashDrawer.getTerm() < 29;
    }

    /** CASH_D_24: attempts >= 7. */
    boolean rule24Attempts(CashDrawer cashDrawer) {
        return cashDrawer.getAttempts() >= 7;
    }

    /** CASH_D_25: ratePercent < 19.31. */
    boolean rule25RatePercent(CashDrawer cashDrawer) {
        return cashDrawer.getRatePercent() != null && cashDrawer.getRatePercent().compareTo(new BigDecimal("19.31")) < 0;
    }

    /** CASH_D_26: score > 30. */
    boolean rule26Score(CashDrawer cashDrawer) {
        return cashDrawer.getScore() > 30;
    }

    /** CASH_D_27: amount < 500. */
    boolean rule27Amount(CashDrawer cashDrawer) {
        return cashDrawer.getAmount() != null && cashDrawer.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_D_28: feeAmount >= 1000. */
    boolean rule28FeeAmount(CashDrawer cashDrawer) {
        return cashDrawer.getFeeAmount() != null && cashDrawer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_D_29: priority < 36. */
    boolean rule29Priority(CashDrawer cashDrawer) {
        return cashDrawer.getPriority() < 36;
    }
}
