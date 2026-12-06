package com.brackenholt.pricing.batch.repository;

import com.brackenholt.pricing.batch.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByNote(String note);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByCustomerId(String customerId);
    List<PriceBook> findByCurrency(String currency);
    List<PriceBook> findByChannel(String channel);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByBranchCode(String branchCode);
    List<PriceBook> findByAccountId(String accountId);
    List<PriceBook> findByReference(String reference);
}
