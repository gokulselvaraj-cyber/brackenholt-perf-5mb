package com.brackenholt.mortgages.gateway.repository;

import com.brackenholt.mortgages.gateway.domain.Product;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    Product save(Product value);

    List<Product> findByReasonCode(String reasonCode);
    List<Product> findByCustomerId(String customerId);
    List<Product> findByEffectiveDate(LocalDate effectiveDate);
    List<Product> findByProductCode(String productCode);
    List<Product> findByCurrency(String currency);
    List<Product> findByReference(String reference);
    List<Product> findByBranchCode(String branchCode);
    List<Product> findByChannel(String channel);
    List<Product> findByApprovedBy(String approvedBy);
    List<Product> findByAccountId(String accountId);
    List<Product> findByRiskBand(String riskBand);
}
