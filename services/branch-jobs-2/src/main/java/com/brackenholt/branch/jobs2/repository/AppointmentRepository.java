package com.brackenholt.branch.jobs2.repository;

import com.brackenholt.branch.jobs2.domain.Appointment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Optional<Appointment> findById(String id);

    Appointment save(Appointment value);

    List<Appointment> findByCurrency(String currency);
    List<Appointment> findByRiskBand(String riskBand);
    List<Appointment> findByProductCode(String productCode);
    List<Appointment> findByRegion(String region);
    List<Appointment> findByEffectiveDate(LocalDate effectiveDate);
    List<Appointment> findByReasonCode(String reasonCode);
    List<Appointment> findByBranchCode(String branchCode);
    List<Appointment> findByStatus(String status);
    List<Appointment> findByAccountId(String accountId);
    List<Appointment> findByChannel(String channel);
    List<Appointment> findByApprovedBy(String approvedBy);
}
