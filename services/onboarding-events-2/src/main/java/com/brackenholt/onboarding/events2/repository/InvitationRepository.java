package com.brackenholt.onboarding.events2.repository;

import com.brackenholt.onboarding.events2.domain.Invitation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InvitationRepository {

    Optional<Invitation> findById(String id);

    Invitation save(Invitation value);

    List<Invitation> findByStatus(String status);
    List<Invitation> findByNote(String note);
    List<Invitation> findByExternalId(String externalId);
    List<Invitation> findByRegion(String region);
    List<Invitation> findByExpiryDate(LocalDate expiryDate);
    List<Invitation> findByRiskBand(String riskBand);
    List<Invitation> findByCurrency(String currency);
    List<Invitation> findByEffectiveDate(LocalDate effectiveDate);
    List<Invitation> findByReference(String reference);
    List<Invitation> findByProductCode(String productCode);
    List<Invitation> findByAccountId(String accountId);
    List<Invitation> findByApprovedBy(String approvedBy);
    List<Invitation> findByChannel(String channel);
    List<Invitation> findByCustomerId(String customerId);
}
