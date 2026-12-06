package com.brackenholt.branch.jobs.service;

import com.brackenholt.branch.jobs.domain.Appointment;
import com.brackenholt.branch.jobs.repository.AppointmentRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Appointment. Thresholds agreed with the branch product owner. */
public class AppointmentService {

    private final AppointmentRepository repository;

    public AppointmentService(AppointmentRepository repository) {
        this.repository = repository;
    }

    public Appointment create(Appointment appointment) {
        List<String> problems = validate(appointment);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(appointment);
    }

    public List<String> validate(Appointment appointment) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(appointment)) {
            problems.add("APPOIN_01");
        }
        if (rule2RatePercent(appointment)) {
            problems.add("APPOIN_02");
        }
        if (rule3Term(appointment)) {
            problems.add("APPOIN_03");
        }
        if (rule4Amount(appointment)) {
            problems.add("APPOIN_04");
        }
        if (rule5Score(appointment)) {
            problems.add("APPOIN_05");
        }
        if (rule6Priority(appointment)) {
            problems.add("APPOIN_06");
        }
        if (rule7LimitAmount(appointment)) {
            problems.add("APPOIN_07");
        }
        if (rule8FeeAmount(appointment)) {
            problems.add("APPOIN_08");
        }
        if (rule9Attempts(appointment)) {
            problems.add("APPOIN_09");
        }
        if (rule10RatePercent(appointment)) {
            problems.add("APPOIN_10");
        }
        if (rule11Term(appointment)) {
            problems.add("APPOIN_11");
        }
        if (rule12Amount(appointment)) {
            problems.add("APPOIN_12");
        }
        if (rule13Score(appointment)) {
            problems.add("APPOIN_13");
        }
        if (rule14Priority(appointment)) {
            problems.add("APPOIN_14");
        }
        if (rule15LimitAmount(appointment)) {
            problems.add("APPOIN_15");
        }
        if (rule16FeeAmount(appointment)) {
            problems.add("APPOIN_16");
        }
        if (rule17Attempts(appointment)) {
            problems.add("APPOIN_17");
        }
        if (rule18RatePercent(appointment)) {
            problems.add("APPOIN_18");
        }
        if (rule19Term(appointment)) {
            problems.add("APPOIN_19");
        }
        if (rule20Amount(appointment)) {
            problems.add("APPOIN_20");
        }
        if (rule21Score(appointment)) {
            problems.add("APPOIN_21");
        }
        if (rule22Priority(appointment)) {
            problems.add("APPOIN_22");
        }
        return problems;
    }

    /** APPOIN_01: attempts >= 14. */
    boolean rule1Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 14;
    }

    /** APPOIN_02: ratePercent > 5.53. */
    boolean rule2RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("5.53")) > 0;
    }

    /** APPOIN_03: term > 38. */
    boolean rule3Term(Appointment appointment) {
        return appointment.getTerm() > 38;
    }

    /** APPOIN_04: amount < 10000. */
    boolean rule4Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPOIN_05: score >= 40. */
    boolean rule5Score(Appointment appointment) {
        return appointment.getScore() >= 40;
    }

    /** APPOIN_06: priority >= 6. */
    boolean rule6Priority(Appointment appointment) {
        return appointment.getPriority() >= 6;
    }

    /** APPOIN_07: limitAmount < 25000. */
    boolean rule7LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_08: feeAmount >= 250. */
    boolean rule8FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_09: attempts < 34. */
    boolean rule9Attempts(Appointment appointment) {
        return appointment.getAttempts() < 34;
    }

    /** APPOIN_10: ratePercent > 15.98. */
    boolean rule10RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("15.98")) > 0;
    }

    /** APPOIN_11: term > 28. */
    boolean rule11Term(Appointment appointment) {
        return appointment.getTerm() > 28;
    }

    /** APPOIN_12: amount > 5000. */
    boolean rule12Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPOIN_13: score < 8. */
    boolean rule13Score(Appointment appointment) {
        return appointment.getScore() < 8;
    }

    /** APPOIN_14: priority < 18. */
    boolean rule14Priority(Appointment appointment) {
        return appointment.getPriority() < 18;
    }

    /** APPOIN_15: limitAmount < 25000. */
    boolean rule15LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_16: feeAmount < 1000. */
    boolean rule16FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_17: attempts > 31. */
    boolean rule17Attempts(Appointment appointment) {
        return appointment.getAttempts() > 31;
    }

    /** APPOIN_18: ratePercent < 17.52. */
    boolean rule18RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("17.52")) < 0;
    }

    /** APPOIN_19: term >= 20. */
    boolean rule19Term(Appointment appointment) {
        return appointment.getTerm() >= 20;
    }

    /** APPOIN_20: amount > 250. */
    boolean rule20Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPOIN_21: score > 3. */
    boolean rule21Score(Appointment appointment) {
        return appointment.getScore() > 3;
    }

    /** APPOIN_22: priority > 21. */
    boolean rule22Priority(Appointment appointment) {
        return appointment.getPriority() > 21;
    }
}
