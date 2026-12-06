package com.brackenholt.cards.gateway.repository;

import com.brackenholt.cards.gateway.domain.Authorisation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AuthorisationRepository {

    Optional<Authorisation> findById(String id);

    Authorisation save(Authorisation value);

    List<Authorisation> findByEffectiveDate(LocalDate effectiveDate);
    List<Authorisation> findByNote(String note);
    List<Authorisation> findByBranchCode(String branchCode);
    List<Authorisation> findByCurrency(String currency);
    List<Authorisation> findByExpiryDate(LocalDate expiryDate);
    List<Authorisation> findByStatus(String status);
    List<Authorisation> findByDueDate(LocalDate dueDate);
    List<Authorisation> findByApprovedBy(String approvedBy);
    List<Authorisation> findByRegion(String region);
    List<Authorisation> findByChannel(String channel);
    List<Authorisation> findByReasonCode(String reasonCode);
    List<Authorisation> findByReference(String reference);
}
