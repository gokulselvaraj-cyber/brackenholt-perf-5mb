package com.brackenholt.onboarding.events2.repository;

import com.brackenholt.onboarding.events2.domain.Applicant;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ApplicantRepository {

    Optional<Applicant> findById(String id);

    Applicant save(Applicant value);

    List<Applicant> findByApprovedBy(String approvedBy);
    List<Applicant> findByCustomerId(String customerId);
    List<Applicant> findByStatus(String status);
    List<Applicant> findByNote(String note);
    List<Applicant> findByExternalId(String externalId);
    List<Applicant> findByProductCode(String productCode);
    List<Applicant> findByReasonCode(String reasonCode);
    List<Applicant> findByChannel(String channel);
    List<Applicant> findByCurrency(String currency);
    List<Applicant> findByRiskBand(String riskBand);
    List<Applicant> findByDueDate(LocalDate dueDate);
}
