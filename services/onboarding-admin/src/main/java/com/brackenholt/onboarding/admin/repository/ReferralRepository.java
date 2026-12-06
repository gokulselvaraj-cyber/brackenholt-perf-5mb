package com.brackenholt.onboarding.admin.repository;

import com.brackenholt.onboarding.admin.domain.Referral;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReferralRepository {

    Optional<Referral> findById(String id);

    Referral save(Referral value);

    List<Referral> findByEffectiveDate(LocalDate effectiveDate);
    List<Referral> findByBranchCode(String branchCode);
    List<Referral> findByAccountId(String accountId);
    List<Referral> findByStatus(String status);
    List<Referral> findByReference(String reference);
    List<Referral> findByRiskBand(String riskBand);
    List<Referral> findByApprovedBy(String approvedBy);
    List<Referral> findByProductCode(String productCode);
    List<Referral> findByDueDate(LocalDate dueDate);
    List<Referral> findByCustomerId(String customerId);
    List<Referral> findByReasonCode(String reasonCode);
    List<Referral> findByCurrency(String currency);
    List<Referral> findByNote(String note);
}
