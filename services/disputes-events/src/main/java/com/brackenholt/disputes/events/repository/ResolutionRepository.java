package com.brackenholt.disputes.events.repository;

import com.brackenholt.disputes.events.domain.Resolution;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ResolutionRepository {

    Optional<Resolution> findById(String id);

    Resolution save(Resolution value);

    List<Resolution> findByStatus(String status);
    List<Resolution> findByApprovedBy(String approvedBy);
    List<Resolution> findByReasonCode(String reasonCode);
    List<Resolution> findByBranchCode(String branchCode);
    List<Resolution> findByReference(String reference);
    List<Resolution> findByRegion(String region);
    List<Resolution> findByCustomerId(String customerId);
    List<Resolution> findByCurrency(String currency);
    List<Resolution> findByExternalId(String externalId);
    List<Resolution> findByProductCode(String productCode);
}
