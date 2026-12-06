package com.brackenholt.insurance.portal.repository;

import com.brackenholt.insurance.portal.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByNote(String note);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByStatus(String status);
    List<Claim> findByChannel(String channel);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByCurrency(String currency);
    List<Claim> findByRegion(String region);
    List<Claim> findByReference(String reference);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByRiskBand(String riskBand);
}
