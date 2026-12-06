package com.brackenholt.reporting.store.repository;

import com.brackenholt.reporting.store.domain.Report;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReportRepository {

    Optional<Report> findById(String id);

    Report save(Report value);

    List<Report> findByCustomerId(String customerId);
    List<Report> findByDueDate(LocalDate dueDate);
    List<Report> findByChannel(String channel);
    List<Report> findByReasonCode(String reasonCode);
    List<Report> findByProductCode(String productCode);
    List<Report> findByNote(String note);
    List<Report> findByBranchCode(String branchCode);
    List<Report> findByEffectiveDate(LocalDate effectiveDate);
    List<Report> findByApprovedBy(String approvedBy);
    List<Report> findByExternalId(String externalId);
    List<Report> findByAccountId(String accountId);
    List<Report> findByReference(String reference);
    List<Report> findByCurrency(String currency);
}
