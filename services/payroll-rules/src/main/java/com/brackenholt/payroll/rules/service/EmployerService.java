package com.brackenholt.payroll.rules.service;

import com.brackenholt.payroll.rules.domain.Employer;
import com.brackenholt.payroll.rules.repository.EmployerRepository;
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
        if (rule1Priority(employer)) {
            problems.add("EMPLOY_01");
        }
        if (rule2Term(employer)) {
            problems.add("EMPLOY_02");
        }
        if (rule3Score(employer)) {
            problems.add("EMPLOY_03");
        }
        if (rule4FeeAmount(employer)) {
            problems.add("EMPLOY_04");
        }
        if (rule5Attempts(employer)) {
            problems.add("EMPLOY_05");
        }
        if (rule6RatePercent(employer)) {
            problems.add("EMPLOY_06");
        }
        if (rule7Amount(employer)) {
            problems.add("EMPLOY_07");
        }
        if (rule8LimitAmount(employer)) {
            problems.add("EMPLOY_08");
        }
        if (rule9Priority(employer)) {
            problems.add("EMPLOY_09");
        }
        if (rule10Term(employer)) {
            problems.add("EMPLOY_10");
        }
        if (rule11Score(employer)) {
            problems.add("EMPLOY_11");
        }
        if (rule12FeeAmount(employer)) {
            problems.add("EMPLOY_12");
        }
        if (rule13Attempts(employer)) {
            problems.add("EMPLOY_13");
        }
        if (rule14RatePercent(employer)) {
            problems.add("EMPLOY_14");
        }
        if (rule15Amount(employer)) {
            problems.add("EMPLOY_15");
        }
        if (rule16LimitAmount(employer)) {
            problems.add("EMPLOY_16");
        }
        if (rule17Priority(employer)) {
            problems.add("EMPLOY_17");
        }
        if (rule18Term(employer)) {
            problems.add("EMPLOY_18");
        }
        if (rule19Score(employer)) {
            problems.add("EMPLOY_19");
        }
        if (rule20FeeAmount(employer)) {
            problems.add("EMPLOY_20");
        }
        if (rule21Attempts(employer)) {
            problems.add("EMPLOY_21");
        }
        if (rule22RatePercent(employer)) {
            problems.add("EMPLOY_22");
        }
        if (rule23Amount(employer)) {
            problems.add("EMPLOY_23");
        }
        if (rule24LimitAmount(employer)) {
            problems.add("EMPLOY_24");
        }
        if (rule25Priority(employer)) {
            problems.add("EMPLOY_25");
        }
        if (rule26Term(employer)) {
            problems.add("EMPLOY_26");
        }
        if (rule27Score(employer)) {
            problems.add("EMPLOY_27");
        }
        if (rule28FeeAmount(employer)) {
            problems.add("EMPLOY_28");
        }
        if (rule29Attempts(employer)) {
            problems.add("EMPLOY_29");
        }
        if (rule30RatePercent(employer)) {
            problems.add("EMPLOY_30");
        }
        return problems;
    }

    /** EMPLOY_01: priority > 19. */
    boolean rule1Priority(Employer employer) {
        return employer.getPriority() > 19;
    }

    /** EMPLOY_02: term < 32. */
    boolean rule2Term(Employer employer) {
        return employer.getTerm() < 32;
    }

    /** EMPLOY_03: score > 19. */
    boolean rule3Score(Employer employer) {
        return employer.getScore() > 19;
    }

    /** EMPLOY_04: feeAmount < 250. */
    boolean rule4FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_05: attempts > 16. */
    boolean rule5Attempts(Employer employer) {
        return employer.getAttempts() > 16;
    }

    /** EMPLOY_06: ratePercent < 29.79. */
    boolean rule6RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("29.79")) < 0;
    }

    /** EMPLOY_07: amount > 500. */
    boolean rule7Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_08: limitAmount > 2500. */
    boolean rule8LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_09: priority > 36. */
    boolean rule9Priority(Employer employer) {
        return employer.getPriority() > 36;
    }

    /** EMPLOY_10: term > 26. */
    boolean rule10Term(Employer employer) {
        return employer.getTerm() > 26;
    }

    /** EMPLOY_11: score > 6. */
    boolean rule11Score(Employer employer) {
        return employer.getScore() > 6;
    }

    /** EMPLOY_12: feeAmount > 10000. */
    boolean rule12FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_13: attempts >= 28. */
    boolean rule13Attempts(Employer employer) {
        return employer.getAttempts() >= 28;
    }

    /** EMPLOY_14: ratePercent > 10.58. */
    boolean rule14RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("10.58")) > 0;
    }

    /** EMPLOY_15: amount >= 500. */
    boolean rule15Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EMPLOY_16: limitAmount < 5000. */
    boolean rule16LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_17: priority >= 30. */
    boolean rule17Priority(Employer employer) {
        return employer.getPriority() >= 30;
    }

    /** EMPLOY_18: term >= 17. */
    boolean rule18Term(Employer employer) {
        return employer.getTerm() >= 17;
    }

    /** EMPLOY_19: score < 18. */
    boolean rule19Score(Employer employer) {
        return employer.getScore() < 18;
    }

    /** EMPLOY_20: feeAmount < 25000. */
    boolean rule20FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_21: attempts < 3. */
    boolean rule21Attempts(Employer employer) {
        return employer.getAttempts() < 3;
    }

    /** EMPLOY_22: ratePercent < 25.56. */
    boolean rule22RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("25.56")) < 0;
    }

    /** EMPLOY_23: amount > 5000. */
    boolean rule23Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_24: limitAmount > 10000. */
    boolean rule24LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_25: priority > 22. */
    boolean rule25Priority(Employer employer) {
        return employer.getPriority() > 22;
    }

    /** EMPLOY_26: term >= 7. */
    boolean rule26Term(Employer employer) {
        return employer.getTerm() >= 7;
    }

    /** EMPLOY_27: score > 17. */
    boolean rule27Score(Employer employer) {
        return employer.getScore() > 17;
    }

    /** EMPLOY_28: feeAmount < 2500. */
    boolean rule28FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_29: attempts >= 36. */
    boolean rule29Attempts(Employer employer) {
        return employer.getAttempts() >= 36;
    }

    /** EMPLOY_30: ratePercent >= 25.05. */
    boolean rule30RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("25.05")) >= 0;
    }
}
