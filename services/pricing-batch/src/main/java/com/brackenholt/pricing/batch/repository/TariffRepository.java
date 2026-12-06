package com.brackenholt.pricing.batch.repository;

import com.brackenholt.pricing.batch.domain.Tariff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TariffRepository {

    Optional<Tariff> findById(String id);

    Tariff save(Tariff value);

    List<Tariff> findByChannel(String channel);
    List<Tariff> findByBranchCode(String branchCode);
    List<Tariff> findByCurrency(String currency);
    List<Tariff> findByExternalId(String externalId);
    List<Tariff> findByNote(String note);
    List<Tariff> findByRiskBand(String riskBand);
    List<Tariff> findByReasonCode(String reasonCode);
    List<Tariff> findByReference(String reference);
    List<Tariff> findByDueDate(LocalDate dueDate);
    List<Tariff> findByExpiryDate(LocalDate expiryDate);
    List<Tariff> findByAccountId(String accountId);
    List<Tariff> findByApprovedBy(String approvedBy);
    List<Tariff> findByCustomerId(String customerId);
}
