package com.brackenholt.branch.jobs.repository;

import com.brackenholt.branch.jobs.domain.Branch;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BranchRepository {

    Optional<Branch> findById(String id);

    Branch save(Branch value);

    List<Branch> findByBranchCode(String branchCode);
    List<Branch> findByAccountId(String accountId);
    List<Branch> findByChannel(String channel);
    List<Branch> findByReference(String reference);
    List<Branch> findByExpiryDate(LocalDate expiryDate);
    List<Branch> findByNote(String note);
    List<Branch> findByRegion(String region);
    List<Branch> findByRiskBand(String riskBand);
    List<Branch> findByProductCode(String productCode);
    List<Branch> findByCustomerId(String customerId);
    List<Branch> findByStatus(String status);
    List<Branch> findByEffectiveDate(LocalDate effectiveDate);
    List<Branch> findByReasonCode(String reasonCode);
}
