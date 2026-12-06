package com.brackenholt.reporting.store.repository;

import com.brackenholt.reporting.store.domain.Subscription;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository {

    Optional<Subscription> findById(String id);

    Subscription save(Subscription value);

    List<Subscription> findByBranchCode(String branchCode);
    List<Subscription> findByExternalId(String externalId);
    List<Subscription> findByChannel(String channel);
    List<Subscription> findByRegion(String region);
    List<Subscription> findByCustomerId(String customerId);
    List<Subscription> findByNote(String note);
    List<Subscription> findByEffectiveDate(LocalDate effectiveDate);
    List<Subscription> findByReasonCode(String reasonCode);
    List<Subscription> findByReference(String reference);
}
