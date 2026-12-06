package com.brackenholt.cards.portal.repository;

import com.brackenholt.cards.portal.domain.Authorisation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AuthorisationRepository {

    Optional<Authorisation> findById(String id);

    Authorisation save(Authorisation value);

    List<Authorisation> findByCurrency(String currency);
    List<Authorisation> findByChannel(String channel);
    List<Authorisation> findByEffectiveDate(LocalDate effectiveDate);
    List<Authorisation> findByBranchCode(String branchCode);
    List<Authorisation> findByAccountId(String accountId);
    List<Authorisation> findByRiskBand(String riskBand);
    List<Authorisation> findByReasonCode(String reasonCode);
    List<Authorisation> findByRegion(String region);
    List<Authorisation> findByNote(String note);
    List<Authorisation> findByProductCode(String productCode);
    List<Authorisation> findByExternalId(String externalId);
    List<Authorisation> findByApprovedBy(String approvedBy);
    List<Authorisation> findByExpiryDate(LocalDate expiryDate);
}
