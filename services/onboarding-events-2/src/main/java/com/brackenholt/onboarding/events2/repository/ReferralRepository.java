package com.brackenholt.onboarding.events2.repository;

import com.brackenholt.onboarding.events2.domain.Referral;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReferralRepository {

    Optional<Referral> findById(String id);

    Referral save(Referral value);

    List<Referral> findByProductCode(String productCode);
    List<Referral> findByEffectiveDate(LocalDate effectiveDate);
    List<Referral> findByCustomerId(String customerId);
    List<Referral> findByRegion(String region);
    List<Referral> findByAccountId(String accountId);
    List<Referral> findByCurrency(String currency);
    List<Referral> findByExpiryDate(LocalDate expiryDate);
    List<Referral> findByReasonCode(String reasonCode);
    List<Referral> findByChannel(String channel);
    List<Referral> findByBranchCode(String branchCode);
    List<Referral> findByRiskBand(String riskBand);
    List<Referral> findByNote(String note);
    List<Referral> findByReference(String reference);
    List<Referral> findByDueDate(LocalDate dueDate);
}
