package com.brackenholt.pricing.batch.repository;

import com.brackenholt.pricing.batch.domain.Discount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DiscountRepository {

    Optional<Discount> findById(String id);

    Discount save(Discount value);

    List<Discount> findByRiskBand(String riskBand);
    List<Discount> findByProductCode(String productCode);
    List<Discount> findByReasonCode(String reasonCode);
    List<Discount> findByCustomerId(String customerId);
    List<Discount> findByCurrency(String currency);
    List<Discount> findByEffectiveDate(LocalDate effectiveDate);
    List<Discount> findByAccountId(String accountId);
    List<Discount> findByApprovedBy(String approvedBy);
    List<Discount> findByBranchCode(String branchCode);
    List<Discount> findByStatus(String status);
    List<Discount> findByReference(String reference);
    List<Discount> findByDueDate(LocalDate dueDate);
}
