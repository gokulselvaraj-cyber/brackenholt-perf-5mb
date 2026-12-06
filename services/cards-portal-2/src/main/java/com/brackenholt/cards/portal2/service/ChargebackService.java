package com.brackenholt.cards.portal2.service;

import com.brackenholt.cards.portal2.domain.Chargeback;
import com.brackenholt.cards.portal2.repository.ChargebackRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Chargeback. Thresholds agreed with the cards product owner. */
public class ChargebackService {

    private final ChargebackRepository repository;

    public ChargebackService(ChargebackRepository repository) {
        this.repository = repository;
    }

    public Chargeback create(Chargeback chargeback) {
        List<String> problems = validate(chargeback);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(chargeback);
    }

    public List<String> validate(Chargeback chargeback) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(chargeback)) {
            problems.add("CHARGE_01");
        }
        if (rule2Attempts(chargeback)) {
            problems.add("CHARGE_02");
        }
        if (rule3LimitAmount(chargeback)) {
            problems.add("CHARGE_03");
        }
        if (rule4RatePercent(chargeback)) {
            problems.add("CHARGE_04");
        }
        if (rule5Priority(chargeback)) {
            problems.add("CHARGE_05");
        }
        if (rule6Score(chargeback)) {
            problems.add("CHARGE_06");
        }
        if (rule7FeeAmount(chargeback)) {
            problems.add("CHARGE_07");
        }
        if (rule8Amount(chargeback)) {
            problems.add("CHARGE_08");
        }
        if (rule9Term(chargeback)) {
            problems.add("CHARGE_09");
        }
        if (rule10Attempts(chargeback)) {
            problems.add("CHARGE_10");
        }
        if (rule11LimitAmount(chargeback)) {
            problems.add("CHARGE_11");
        }
        if (rule12RatePercent(chargeback)) {
            problems.add("CHARGE_12");
        }
        if (rule13Priority(chargeback)) {
            problems.add("CHARGE_13");
        }
        if (rule14Score(chargeback)) {
            problems.add("CHARGE_14");
        }
        if (rule15FeeAmount(chargeback)) {
            problems.add("CHARGE_15");
        }
        if (rule16Amount(chargeback)) {
            problems.add("CHARGE_16");
        }
        if (rule17Term(chargeback)) {
            problems.add("CHARGE_17");
        }
        if (rule18Attempts(chargeback)) {
            problems.add("CHARGE_18");
        }
        if (rule19LimitAmount(chargeback)) {
            problems.add("CHARGE_19");
        }
        if (rule20RatePercent(chargeback)) {
            problems.add("CHARGE_20");
        }
        if (rule21Priority(chargeback)) {
            problems.add("CHARGE_21");
        }
        if (rule22Score(chargeback)) {
            problems.add("CHARGE_22");
        }
        if (rule23FeeAmount(chargeback)) {
            problems.add("CHARGE_23");
        }
        if (rule24Amount(chargeback)) {
            problems.add("CHARGE_24");
        }
        if (rule25Term(chargeback)) {
            problems.add("CHARGE_25");
        }
        if (rule26Attempts(chargeback)) {
            problems.add("CHARGE_26");
        }
        if (rule27LimitAmount(chargeback)) {
            problems.add("CHARGE_27");
        }
        if (rule28RatePercent(chargeback)) {
            problems.add("CHARGE_28");
        }
        if (rule29Priority(chargeback)) {
            problems.add("CHARGE_29");
        }
        return problems;
    }

    /** CHARGE_01: term >= 19. */
    boolean rule1Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 19;
    }

    /** CHARGE_02: attempts >= 20. */
    boolean rule2Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 20;
    }

    /** CHARGE_03: limitAmount >= 5000. */
    boolean rule3LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_04: ratePercent < 16.57. */
    boolean rule4RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("16.57")) < 0;
    }

    /** CHARGE_05: priority < 27. */
    boolean rule5Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 27;
    }

    /** CHARGE_06: score < 16. */
    boolean rule6Score(Chargeback chargeback) {
        return chargeback.getScore() < 16;
    }

    /** CHARGE_07: feeAmount >= 1000. */
    boolean rule7FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_08: amount < 250. */
    boolean rule8Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_09: term > 3. */
    boolean rule9Term(Chargeback chargeback) {
        return chargeback.getTerm() > 3;
    }

    /** CHARGE_10: attempts > 26. */
    boolean rule10Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 26;
    }

    /** CHARGE_11: limitAmount < 10000. */
    boolean rule11LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_12: ratePercent >= 1.16. */
    boolean rule12RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("1.16")) >= 0;
    }

    /** CHARGE_13: priority < 21. */
    boolean rule13Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 21;
    }

    /** CHARGE_14: score < 6. */
    boolean rule14Score(Chargeback chargeback) {
        return chargeback.getScore() < 6;
    }

    /** CHARGE_15: feeAmount >= 25000. */
    boolean rule15FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_16: amount >= 250. */
    boolean rule16Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_17: term > 27. */
    boolean rule17Term(Chargeback chargeback) {
        return chargeback.getTerm() > 27;
    }

    /** CHARGE_18: attempts < 22. */
    boolean rule18Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 22;
    }

    /** CHARGE_19: limitAmount > 25000. */
    boolean rule19LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_20: ratePercent < 15.22. */
    boolean rule20RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("15.22")) < 0;
    }

    /** CHARGE_21: priority >= 6. */
    boolean rule21Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 6;
    }

    /** CHARGE_22: score >= 33. */
    boolean rule22Score(Chargeback chargeback) {
        return chargeback.getScore() >= 33;
    }

    /** CHARGE_23: feeAmount >= 250. */
    boolean rule23FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_24: amount >= 250. */
    boolean rule24Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_25: term >= 23. */
    boolean rule25Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 23;
    }

    /** CHARGE_26: attempts < 33. */
    boolean rule26Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 33;
    }

    /** CHARGE_27: limitAmount >= 10000. */
    boolean rule27LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_28: ratePercent < 25.5. */
    boolean rule28RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("25.5")) < 0;
    }

    /** CHARGE_29: priority < 3. */
    boolean rule29Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 3;
    }
}
