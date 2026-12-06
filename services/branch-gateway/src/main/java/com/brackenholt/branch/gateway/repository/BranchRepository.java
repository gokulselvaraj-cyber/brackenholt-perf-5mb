package com.brackenholt.branch.gateway.repository;

import com.brackenholt.branch.gateway.domain.Branch;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BranchRepository {

    Optional<Branch> findById(String id);

    Branch save(Branch value);

    List<Branch> findByBranchCode(String branchCode);
    List<Branch> findByExternalId(String externalId);
    List<Branch> findByChannel(String channel);
    List<Branch> findByCustomerId(String customerId);
    List<Branch> findByExpiryDate(LocalDate expiryDate);
    List<Branch> findByCurrency(String currency);
    List<Branch> findByNote(String note);
    List<Branch> findByReference(String reference);
    List<Branch> findByApprovedBy(String approvedBy);
    List<Branch> findByDueDate(LocalDate dueDate);
}
