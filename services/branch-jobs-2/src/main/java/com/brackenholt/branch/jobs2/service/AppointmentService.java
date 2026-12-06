package com.brackenholt.branch.jobs2.service;

import com.brackenholt.branch.jobs2.domain.Appointment;
import com.brackenholt.branch.jobs2.repository.AppointmentRepository;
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
        if (rule1RatePercent(appointment)) {
            problems.add("APPOIN_01");
        }
        if (rule2Attempts(appointment)) {
            problems.add("APPOIN_02");
        }
        if (rule3FeeAmount(appointment)) {
            problems.add("APPOIN_03");
        }
        if (rule4Score(appointment)) {
            problems.add("APPOIN_04");
        }
        if (rule5Priority(appointment)) {
            problems.add("APPOIN_05");
        }
        if (rule6LimitAmount(appointment)) {
            problems.add("APPOIN_06");
        }
        if (rule7Amount(appointment)) {
            problems.add("APPOIN_07");
        }
        if (rule8Term(appointment)) {
            problems.add("APPOIN_08");
        }
        return problems;
    }

    /** APPOIN_01: ratePercent < 15.84. */
    boolean rule1RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("15.84")) < 0;
    }

    /** APPOIN_02: attempts < 37. */
    boolean rule2Attempts(Appointment appointment) {
        return appointment.getAttempts() < 37;
    }

    /** APPOIN_03: feeAmount >= 1000. */
    boolean rule3FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPOIN_04: score > 14. */
    boolean rule4Score(Appointment appointment) {
        return appointment.getScore() > 14;
    }

    /** APPOIN_05: priority < 17. */
    boolean rule5Priority(Appointment appointment) {
        return appointment.getPriority() < 17;
    }

    /** APPOIN_06: limitAmount >= 25000. */
    boolean rule6LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_07: amount >= 250. */
    boolean rule7Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_08: term >= 40. */
    boolean rule8Term(Appointment appointment) {
        return appointment.getTerm() >= 40;
    }
}
