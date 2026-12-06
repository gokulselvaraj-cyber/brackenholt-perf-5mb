package com.brackenholt.reporting.worker2.repository;

import com.brackenholt.reporting.worker2.domain.Schedule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository {

    Optional<Schedule> findById(String id);

    Schedule save(Schedule value);

    List<Schedule> findByChannel(String channel);
    List<Schedule> findByExpiryDate(LocalDate expiryDate);
    List<Schedule> findByApprovedBy(String approvedBy);
    List<Schedule> findByNote(String note);
    List<Schedule> findByReference(String reference);
    List<Schedule> findByBranchCode(String branchCode);
    List<Schedule> findByCustomerId(String customerId);
    List<Schedule> findByEffectiveDate(LocalDate effectiveDate);
    List<Schedule> findByStatus(String status);
    List<Schedule> findByReasonCode(String reasonCode);
    List<Schedule> findByExternalId(String externalId);
    List<Schedule> findByAccountId(String accountId);
}
