package com.brackenholt.reporting.worker2.repository;

import com.brackenholt.reporting.worker2.domain.Subscription;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository {

    Optional<Subscription> findById(String id);

    Subscription save(Subscription value);

    List<Subscription> findByExpiryDate(LocalDate expiryDate);
    List<Subscription> findByReference(String reference);
    List<Subscription> findByNote(String note);
    List<Subscription> findByDueDate(LocalDate dueDate);
    List<Subscription> findByRiskBand(String riskBand);
    List<Subscription> findByApprovedBy(String approvedBy);
    List<Subscription> findByAccountId(String accountId);
    List<Subscription> findByCurrency(String currency);
    List<Subscription> findByCustomerId(String customerId);
    List<Subscription> findByChannel(String channel);
    List<Subscription> findByStatus(String status);
    List<Subscription> findByReasonCode(String reasonCode);
    List<Subscription> findByRegion(String region);
}
