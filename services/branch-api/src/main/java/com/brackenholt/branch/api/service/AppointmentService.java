package com.brackenholt.branch.api.service;

import com.brackenholt.branch.api.domain.Appointment;
import com.brackenholt.branch.api.repository.AppointmentRepository;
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
        if (rule1FeeAmount(appointment)) {
            problems.add("APPOIN_01");
        }
        if (rule2LimitAmount(appointment)) {
            problems.add("APPOIN_02");
        }
        if (rule3Amount(appointment)) {
            problems.add("APPOIN_03");
        }
        if (rule4Attempts(appointment)) {
            problems.add("APPOIN_04");
        }
        if (rule5Score(appointment)) {
            problems.add("APPOIN_05");
        }
        if (rule6Priority(appointment)) {
            problems.add("APPOIN_06");
        }
        if (rule7Term(appointment)) {
            problems.add("APPOIN_07");
        }
        return problems;
    }

    /** APPOIN_01: feeAmount > 10000. */
    boolean rule1FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_02: limitAmount < 250. */
    boolean rule2LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_03: amount >= 25000. */
    boolean rule3Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_04: attempts > 14. */
    boolean rule4Attempts(Appointment appointment) {
        return appointment.getAttempts() > 14;
    }

    /** APPOIN_05: score >= 7. */
    boolean rule5Score(Appointment appointment) {
        return appointment.getScore() >= 7;
    }

    /** APPOIN_06: priority > 4. */
    boolean rule6Priority(Appointment appointment) {
        return appointment.getPriority() > 4;
    }

    /** APPOIN_07: term < 25. */
    boolean rule7Term(Appointment appointment) {
        return appointment.getTerm() < 25;
    }
}
