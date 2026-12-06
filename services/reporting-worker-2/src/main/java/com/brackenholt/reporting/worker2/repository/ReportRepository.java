package com.brackenholt.reporting.worker2.repository;

import com.brackenholt.reporting.worker2.domain.Report;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReportRepository {

    Optional<Report> findById(String id);

    Report save(Report value);

    List<Report> findByAccountId(String accountId);
    List<Report> findByBranchCode(String branchCode);
    List<Report> findByReasonCode(String reasonCode);
    List<Report> findByReference(String reference);
    List<Report> findByExpiryDate(LocalDate expiryDate);
    List<Report> findByNote(String note);
    List<Report> findByExternalId(String externalId);
    List<Report> findByChannel(String channel);
    List<Report> findByDueDate(LocalDate dueDate);
    List<Report> findByRegion(String region);
    List<Report> findByProductCode(String productCode);
    List<Report> findByStatus(String status);
    List<Report> findByCurrency(String currency);
    List<Report> findByRiskBand(String riskBand);
    List<Report> findByEffectiveDate(LocalDate effectiveDate);
}
