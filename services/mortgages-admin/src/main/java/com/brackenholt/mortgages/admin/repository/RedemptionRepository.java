package com.brackenholt.mortgages.admin.repository;

import com.brackenholt.mortgages.admin.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByReasonCode(String reasonCode);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByNote(String note);
    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByRegion(String region);
    List<Redemption> findByDueDate(LocalDate dueDate);
}
