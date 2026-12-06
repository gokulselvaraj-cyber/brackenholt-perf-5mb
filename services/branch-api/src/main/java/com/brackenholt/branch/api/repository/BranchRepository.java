package com.brackenholt.branch.api.repository;

import com.brackenholt.branch.api.domain.Branch;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BranchRepository {

    Optional<Branch> findById(String id);

    Branch save(Branch value);

    List<Branch> findByApprovedBy(String approvedBy);
    List<Branch> findByCurrency(String currency);
    List<Branch> findByRiskBand(String riskBand);
    List<Branch> findByReference(String reference);
    List<Branch> findByRegion(String region);
    List<Branch> findByExpiryDate(LocalDate expiryDate);
    List<Branch> findByNote(String note);
    List<Branch> findByDueDate(LocalDate dueDate);
    List<Branch> findByEffectiveDate(LocalDate effectiveDate);
    List<Branch> findByCustomerId(String customerId);
    List<Branch> findByExternalId(String externalId);
}
