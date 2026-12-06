package com.brackenholt.rewards.insights.repository;

import com.brackenholt.rewards.insights.domain.Partner;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PartnerRepository {

    Optional<Partner> findById(String id);

    Partner save(Partner value);

    List<Partner> findByStatus(String status);
    List<Partner> findByCustomerId(String customerId);
    List<Partner> findByNote(String note);
    List<Partner> findByRegion(String region);
    List<Partner> findByExternalId(String externalId);
    List<Partner> findByChannel(String channel);
    List<Partner> findByExpiryDate(LocalDate expiryDate);
    List<Partner> findByApprovedBy(String approvedBy);
    List<Partner> findByReference(String reference);
    List<Partner> findByAccountId(String accountId);
    List<Partner> findByDueDate(LocalDate dueDate);
    List<Partner> findByCurrency(String currency);
    List<Partner> findByReasonCode(String reasonCode);
}
