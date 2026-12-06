package com.brackenholt.onboarding.admin.repository;

import com.brackenholt.onboarding.admin.domain.Applicant;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ApplicantRepository {

    Optional<Applicant> findById(String id);

    Applicant save(Applicant value);

    List<Applicant> findByCurrency(String currency);
    List<Applicant> findByReference(String reference);
    List<Applicant> findByRiskBand(String riskBand);
    List<Applicant> findByExpiryDate(LocalDate expiryDate);
    List<Applicant> findByBranchCode(String branchCode);
    List<Applicant> findByStatus(String status);
    List<Applicant> findByApprovedBy(String approvedBy);
    List<Applicant> findByDueDate(LocalDate dueDate);
    List<Applicant> findByAccountId(String accountId);
    List<Applicant> findByProductCode(String productCode);
    List<Applicant> findByEffectiveDate(LocalDate effectiveDate);
    List<Applicant> findByChannel(String channel);
    List<Applicant> findByNote(String note);
}
