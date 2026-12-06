package com.brackenholt.cards.admin.repository;

import com.brackenholt.cards.admin.domain.Authorisation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AuthorisationRepository {

    Optional<Authorisation> findById(String id);

    Authorisation save(Authorisation value);

    List<Authorisation> findByChannel(String channel);
    List<Authorisation> findByStatus(String status);
    List<Authorisation> findByEffectiveDate(LocalDate effectiveDate);
    List<Authorisation> findByCurrency(String currency);
    List<Authorisation> findByExternalId(String externalId);
    List<Authorisation> findByExpiryDate(LocalDate expiryDate);
    List<Authorisation> findByBranchCode(String branchCode);
    List<Authorisation> findByDueDate(LocalDate dueDate);
    List<Authorisation> findByProductCode(String productCode);
    List<Authorisation> findByRiskBand(String riskBand);
    List<Authorisation> findByNote(String note);
    List<Authorisation> findByReference(String reference);
    List<Authorisation> findByRegion(String region);
}
