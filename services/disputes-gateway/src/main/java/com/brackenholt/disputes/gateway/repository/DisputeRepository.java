package com.brackenholt.disputes.gateway.repository;

import com.brackenholt.disputes.gateway.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByStatus(String status);
    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByDueDate(LocalDate dueDate);
    List<Dispute> findByRegion(String region);
    List<Dispute> findByReasonCode(String reasonCode);
    List<Dispute> findByCurrency(String currency);
    List<Dispute> findByExpiryDate(LocalDate expiryDate);
    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByReference(String reference);
    List<Dispute> findByChannel(String channel);
    List<Dispute> findByBranchCode(String branchCode);
}
