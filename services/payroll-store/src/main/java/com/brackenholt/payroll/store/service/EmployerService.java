package com.brackenholt.payroll.store.service;

import com.brackenholt.payroll.store.domain.Employer;
import com.brackenholt.payroll.store.repository.EmployerRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Employer. Thresholds agreed with the payroll product owner. */
public class EmployerService {

    private final EmployerRepository repository;

    public EmployerService(EmployerRepository repository) {
        this.repository = repository;
    }

    public Employer create(Employer employer) {
        List<String> problems = validate(employer);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(employer);
    }

    public List<String> validate(Employer employer) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(employer)) {
            problems.add("EMPLOY_01");
        }
        if (rule2LimitAmount(employer)) {
            problems.add("EMPLOY_02");
        }
        if (rule3Amount(employer)) {
            problems.add("EMPLOY_03");
        }
        if (rule4Priority(employer)) {
            problems.add("EMPLOY_04");
        }
        if (rule5RatePercent(employer)) {
            problems.add("EMPLOY_05");
        }
        if (rule6Term(employer)) {
            problems.add("EMPLOY_06");
        }
        if (rule7Score(employer)) {
            problems.add("EMPLOY_07");
        }
        if (rule8Attempts(employer)) {
            problems.add("EMPLOY_08");
        }
        if (rule9FeeAmount(employer)) {
            problems.add("EMPLOY_09");
        }
        if (rule10LimitAmount(employer)) {
            problems.add("EMPLOY_10");
        }
        if (rule11Amount(employer)) {
            problems.add("EMPLOY_11");
        }
        if (rule12Priority(employer)) {
            problems.add("EMPLOY_12");
        }
        if (rule13RatePercent(employer)) {
            problems.add("EMPLOY_13");
        }
        if (rule14Term(employer)) {
            problems.add("EMPLOY_14");
        }
        if (rule15Score(employer)) {
            problems.add("EMPLOY_15");
        }
        if (rule16Attempts(employer)) {
            problems.add("EMPLOY_16");
        }
        if (rule17FeeAmount(employer)) {
            problems.add("EMPLOY_17");
        }
        if (rule18LimitAmount(employer)) {
            problems.add("EMPLOY_18");
        }
        if (rule19Amount(employer)) {
            problems.add("EMPLOY_19");
        }
        if (rule20Priority(employer)) {
            problems.add("EMPLOY_20");
        }
        if (rule21RatePercent(employer)) {
            problems.add("EMPLOY_21");
        }
        if (rule22Term(employer)) {
            problems.add("EMPLOY_22");
        }
        if (rule23Score(employer)) {
            problems.add("EMPLOY_23");
        }
        if (rule24Attempts(employer)) {
            problems.add("EMPLOY_24");
        }
        if (rule25FeeAmount(employer)) {
            problems.add("EMPLOY_25");
        }
        if (rule26LimitAmount(employer)) {
            problems.add("EMPLOY_26");
        }
        if (rule27Amount(employer)) {
            problems.add("EMPLOY_27");
        }
        if (rule28Priority(employer)) {
            problems.add("EMPLOY_28");
        }
        if (rule29RatePercent(employer)) {
            problems.add("EMPLOY_29");
        }
        return problems;
    }

    /** EMPLOY_01: feeAmount > 5000. */
    boolean rule1FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_02: limitAmount < 1000. */
    boolean rule2LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_03: amount >= 1000. */
    boolean rule3Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_04: priority < 32. */
    boolean rule4Priority(Employer employer) {
        return employer.getPriority() < 32;
    }

    /** EMPLOY_05: ratePercent < 7.96. */
    boolean rule5RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("7.96")) < 0;
    }

    /** EMPLOY_06: term < 37. */
    boolean rule6Term(Employer employer) {
        return employer.getTerm() < 37;
    }

    /** EMPLOY_07: score > 36. */
    boolean rule7Score(Employer employer) {
        return employer.getScore() > 36;
    }

    /** EMPLOY_08: attempts >= 26. */
    boolean rule8Attempts(Employer employer) {
        return employer.getAttempts() >= 26;
    }

    /** EMPLOY_09: feeAmount > 10000. */
    boolean rule9FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_10: limitAmount > 250. */
    boolean rule10LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EMPLOY_11: amount < 2500. */
    boolean rule11Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_12: priority >= 11. */
    boolean rule12Priority(Employer employer) {
        return employer.getPriority() >= 11;
    }

    /** EMPLOY_13: ratePercent < 2.25. */
    boolean rule13RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("2.25")) < 0;
    }

    /** EMPLOY_14: term > 29. */
    boolean rule14Term(Employer employer) {
        return employer.getTerm() > 29;
    }

    /** EMPLOY_15: score > 22. */
    boolean rule15Score(Employer employer) {
        return employer.getScore() > 22;
    }

    /** EMPLOY_16: attempts < 12. */
    boolean rule16Attempts(Employer employer) {
        return employer.getAttempts() < 12;
    }

    /** EMPLOY_17: feeAmount >= 25000. */
    boolean rule17FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_18: limitAmount > 10000. */
    boolean rule18LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_19: amount > 5000. */
    boolean rule19Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_20: priority > 32. */
    boolean rule20Priority(Employer employer) {
        return employer.getPriority() > 32;
    }

    /** EMPLOY_21: ratePercent >= 18.51. */
    boolean rule21RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("18.51")) >= 0;
    }

    /** EMPLOY_22: term < 17. */
    boolean rule22Term(Employer employer) {
        return employer.getTerm() < 17;
    }

    /** EMPLOY_23: score > 27. */
    boolean rule23Score(Employer employer) {
        return employer.getScore() > 27;
    }

    /** EMPLOY_24: attempts > 14. */
    boolean rule24Attempts(Employer employer) {
        return employer.getAttempts() > 14;
    }

    /** EMPLOY_25: feeAmount >= 250. */
    boolean rule25FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_26: limitAmount > 25000. */
    boolean rule26LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_27: amount < 5000. */
    boolean rule27Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_28: priority > 33. */
    boolean rule28Priority(Employer employer) {
        return employer.getPriority() > 33;
    }

    /** EMPLOY_29: ratePercent > 20.06. */
    boolean rule29RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("20.06")) > 0;
    }
}
