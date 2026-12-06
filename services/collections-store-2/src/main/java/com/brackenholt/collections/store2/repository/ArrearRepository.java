package com.brackenholt.collections.store2.repository;

import com.brackenholt.collections.store2.domain.Arrear;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ArrearRepository {

    Optional<Arrear> findById(String id);

    Arrear save(Arrear value);

    List<Arrear> findByCurrency(String currency);
    List<Arrear> findByReasonCode(String reasonCode);
    List<Arrear> findByRegion(String region);
    List<Arrear> findByProductCode(String productCode);
    List<Arrear> findByExternalId(String externalId);
    List<Arrear> findByApprovedBy(String approvedBy);
    List<Arrear> findByChannel(String channel);
    List<Arrear> findByExpiryDate(LocalDate expiryDate);
    List<Arrear> findByRiskBand(String riskBand);
    List<Arrear> findByAccountId(String accountId);
    List<Arrear> findByDueDate(LocalDate dueDate);
    List<Arrear> findByEffectiveDate(LocalDate effectiveDate);
}
