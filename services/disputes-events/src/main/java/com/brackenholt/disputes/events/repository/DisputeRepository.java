package com.brackenholt.disputes.events.repository;

import com.brackenholt.disputes.events.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByAccountId(String accountId);
    List<Dispute> findByReasonCode(String reasonCode);
    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByChannel(String channel);
    List<Dispute> findByBranchCode(String branchCode);
    List<Dispute> findByExpiryDate(LocalDate expiryDate);
    List<Dispute> findByRegion(String region);
    List<Dispute> findByExternalId(String externalId);
    List<Dispute> findByCustomerId(String customerId);
    List<Dispute> findByCurrency(String currency);
    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByStatus(String status);
    List<Dispute> findByDueDate(LocalDate dueDate);
}
