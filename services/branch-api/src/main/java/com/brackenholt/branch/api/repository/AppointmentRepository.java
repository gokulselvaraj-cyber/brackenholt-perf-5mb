package com.brackenholt.branch.api.repository;

import com.brackenholt.branch.api.domain.Appointment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Optional<Appointment> findById(String id);

    Appointment save(Appointment value);

    List<Appointment> findByRiskBand(String riskBand);
    List<Appointment> findByExpiryDate(LocalDate expiryDate);
    List<Appointment> findByCustomerId(String customerId);
    List<Appointment> findByCurrency(String currency);
    List<Appointment> findByChannel(String channel);
    List<Appointment> findByEffectiveDate(LocalDate effectiveDate);
    List<Appointment> findByStatus(String status);
    List<Appointment> findByReference(String reference);
    List<Appointment> findByNote(String note);
    List<Appointment> findByExternalId(String externalId);
    List<Appointment> findByAccountId(String accountId);
    List<Appointment> findByDueDate(LocalDate dueDate);
    List<Appointment> findByReasonCode(String reasonCode);
}
