package com.brackenholt.branch.jobs.repository;

import com.brackenholt.branch.jobs.domain.Appointment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Optional<Appointment> findById(String id);

    Appointment save(Appointment value);

    List<Appointment> findByCustomerId(String customerId);
    List<Appointment> findByNote(String note);
    List<Appointment> findByCurrency(String currency);
    List<Appointment> findByAccountId(String accountId);
    List<Appointment> findByRiskBand(String riskBand);
    List<Appointment> findByChannel(String channel);
    List<Appointment> findByStatus(String status);
    List<Appointment> findByApprovedBy(String approvedBy);
    List<Appointment> findByDueDate(LocalDate dueDate);
    List<Appointment> findByEffectiveDate(LocalDate effectiveDate);
    List<Appointment> findByReference(String reference);
    List<Appointment> findByReasonCode(String reasonCode);
}
