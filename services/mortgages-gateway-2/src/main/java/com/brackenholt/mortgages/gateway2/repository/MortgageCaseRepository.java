package com.brackenholt.mortgages.gateway2.repository;

import com.brackenholt.mortgages.gateway2.domain.MortgageCase;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MortgageCaseRepository {

    Optional<MortgageCase> findById(String id);

    MortgageCase save(MortgageCase value);

    List<MortgageCase> findByExternalId(String externalId);
    List<MortgageCase> findByChannel(String channel);
    List<MortgageCase> findByAccountId(String accountId);
    List<MortgageCase> findByRegion(String region);
    List<MortgageCase> findByApprovedBy(String approvedBy);
    List<MortgageCase> findByReasonCode(String reasonCode);
    List<MortgageCase> findByExpiryDate(LocalDate expiryDate);
    List<MortgageCase> findByRiskBand(String riskBand);
    List<MortgageCase> findByCurrency(String currency);
    List<MortgageCase> findByCustomerId(String customerId);
    List<MortgageCase> findByStatus(String status);
    List<MortgageCase> findByNote(String note);
    List<MortgageCase> findByEffectiveDate(LocalDate effectiveDate);
}
