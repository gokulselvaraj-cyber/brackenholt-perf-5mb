package com.brackenholt.onboarding.api2.repository;

import com.brackenholt.onboarding.api2.domain.Applicant;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ApplicantRepository {

    Optional<Applicant> findById(String id);

    Applicant save(Applicant value);

    List<Applicant> findByStatus(String status);
    List<Applicant> findByExpiryDate(LocalDate expiryDate);
    List<Applicant> findByProductCode(String productCode);
    List<Applicant> findByCurrency(String currency);
    List<Applicant> findByEffectiveDate(LocalDate effectiveDate);
    List<Applicant> findByRegion(String region);
    List<Applicant> findByReasonCode(String reasonCode);
    List<Applicant> findByAccountId(String accountId);
    List<Applicant> findByRiskBand(String riskBand);
    List<Applicant> findByChannel(String channel);
    List<Applicant> findByApprovedBy(String approvedBy);
    List<Applicant> findByExternalId(String externalId);
}
