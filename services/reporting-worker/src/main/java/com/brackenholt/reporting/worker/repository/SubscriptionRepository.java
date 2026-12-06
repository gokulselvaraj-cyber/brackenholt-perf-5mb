package com.brackenholt.reporting.worker.repository;

import com.brackenholt.reporting.worker.domain.Subscription;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository {

    Optional<Subscription> findById(String id);

    Subscription save(Subscription value);

    List<Subscription> findByDueDate(LocalDate dueDate);
    List<Subscription> findByAccountId(String accountId);
    List<Subscription> findByCurrency(String currency);
    List<Subscription> findByCustomerId(String customerId);
    List<Subscription> findByBranchCode(String branchCode);
    List<Subscription> findByReference(String reference);
    List<Subscription> findByReasonCode(String reasonCode);
    List<Subscription> findByProductCode(String productCode);
    List<Subscription> findByRegion(String region);
    List<Subscription> findByNote(String note);
    List<Subscription> findByApprovedBy(String approvedBy);
    List<Subscription> findByChannel(String channel);
}
