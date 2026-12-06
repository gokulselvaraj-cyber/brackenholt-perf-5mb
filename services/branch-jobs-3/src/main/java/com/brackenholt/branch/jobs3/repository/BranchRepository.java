package com.brackenholt.branch.jobs3.repository;

import com.brackenholt.branch.jobs3.domain.Branch;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BranchRepository {

    Optional<Branch> findById(String id);

    Branch save(Branch value);

    List<Branch> findByReference(String reference);
    List<Branch> findByStatus(String status);
    List<Branch> findByRiskBand(String riskBand);
    List<Branch> findByReasonCode(String reasonCode);
    List<Branch> findByApprovedBy(String approvedBy);
    List<Branch> findByRegion(String region);
    List<Branch> findByBranchCode(String branchCode);
    List<Branch> findByCurrency(String currency);
    List<Branch> findByExternalId(String externalId);
    List<Branch> findByDueDate(LocalDate dueDate);
    List<Branch> findByExpiryDate(LocalDate expiryDate);
    List<Branch> findByChannel(String channel);
    List<Branch> findByCustomerId(String customerId);
}
