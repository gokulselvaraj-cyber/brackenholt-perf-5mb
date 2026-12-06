package com.brackenholt.disputes.rules.repository;

import com.brackenholt.disputes.rules.domain.Resolution;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ResolutionRepository {

    Optional<Resolution> findById(String id);

    Resolution save(Resolution value);

    List<Resolution> findByRiskBand(String riskBand);
    List<Resolution> findByChannel(String channel);
    List<Resolution> findByProductCode(String productCode);
    List<Resolution> findByStatus(String status);
    List<Resolution> findByRegion(String region);
    List<Resolution> findByReference(String reference);
    List<Resolution> findByEffectiveDate(LocalDate effectiveDate);
    List<Resolution> findByBranchCode(String branchCode);
    List<Resolution> findByReasonCode(String reasonCode);
    List<Resolution> findByDueDate(LocalDate dueDate);
    List<Resolution> findByApprovedBy(String approvedBy);
    List<Resolution> findByCurrency(String currency);
}
