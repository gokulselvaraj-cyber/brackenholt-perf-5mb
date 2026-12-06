package com.brackenholt.collections.store2.repository;

import com.brackenholt.collections.store2.domain.PromiseToPay;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PromiseToPayRepository {

    Optional<PromiseToPay> findById(String id);

    PromiseToPay save(PromiseToPay value);

    List<PromiseToPay> findByReference(String reference);
    List<PromiseToPay> findByReasonCode(String reasonCode);
    List<PromiseToPay> findByApprovedBy(String approvedBy);
    List<PromiseToPay> findByNote(String note);
    List<PromiseToPay> findByCurrency(String currency);
    List<PromiseToPay> findByBranchCode(String branchCode);
    List<PromiseToPay> findByRiskBand(String riskBand);
    List<PromiseToPay> findByEffectiveDate(LocalDate effectiveDate);
    List<PromiseToPay> findByChannel(String channel);
    List<PromiseToPay> findByExternalId(String externalId);
    List<PromiseToPay> findByExpiryDate(LocalDate expiryDate);
    List<PromiseToPay> findByAccountId(String accountId);
    List<PromiseToPay> findByProductCode(String productCode);
}
