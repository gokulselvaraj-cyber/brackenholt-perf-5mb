package com.brackenholt.insurance.adapter.repository;

import com.brackenholt.insurance.adapter.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByRiskBand(String riskBand);
    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByReference(String reference);
    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByRegion(String region);
    List<Claim> findByStatus(String status);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByCurrency(String currency);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByChannel(String channel);
}
