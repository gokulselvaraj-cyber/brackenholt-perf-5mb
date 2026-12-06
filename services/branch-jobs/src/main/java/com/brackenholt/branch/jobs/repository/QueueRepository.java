package com.brackenholt.branch.jobs.repository;

import com.brackenholt.branch.jobs.domain.Queue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QueueRepository {

    Optional<Queue> findById(String id);

    Queue save(Queue value);

    List<Queue> findByExpiryDate(LocalDate expiryDate);
    List<Queue> findByExternalId(String externalId);
    List<Queue> findByNote(String note);
    List<Queue> findByRegion(String region);
    List<Queue> findByChannel(String channel);
    List<Queue> findByRiskBand(String riskBand);
    List<Queue> findByCurrency(String currency);
    List<Queue> findByReference(String reference);
    List<Queue> findByApprovedBy(String approvedBy);
    List<Queue> findByReasonCode(String reasonCode);
    List<Queue> findByAccountId(String accountId);
}
