package com.brackenholt.fx.portal2.repository;

import com.brackenholt.fx.portal2.domain.Netting;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface NettingRepository {

    Optional<Netting> findById(String id);

    Netting save(Netting value);

    List<Netting> findByEffectiveDate(LocalDate effectiveDate);
    List<Netting> findByCurrency(String currency);
    List<Netting> findByNote(String note);
    List<Netting> findByApprovedBy(String approvedBy);
    List<Netting> findByAccountId(String accountId);
    List<Netting> findByCustomerId(String customerId);
    List<Netting> findByProductCode(String productCode);
    List<Netting> findByRiskBand(String riskBand);
    List<Netting> findByDueDate(LocalDate dueDate);
    List<Netting> findByRegion(String region);
    List<Netting> findByStatus(String status);
    List<Netting> findByChannel(String channel);
    List<Netting> findByExpiryDate(LocalDate expiryDate);
}
