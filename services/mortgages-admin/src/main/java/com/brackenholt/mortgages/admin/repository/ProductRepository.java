package com.brackenholt.mortgages.admin.repository;

import com.brackenholt.mortgages.admin.domain.Product;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    Product save(Product value);

    List<Product> findByExpiryDate(LocalDate expiryDate);
    List<Product> findByRiskBand(String riskBand);
    List<Product> findByCurrency(String currency);
    List<Product> findByStatus(String status);
    List<Product> findByRegion(String region);
    List<Product> findByChannel(String channel);
    List<Product> findByEffectiveDate(LocalDate effectiveDate);
    List<Product> findByReference(String reference);
    List<Product> findByApprovedBy(String approvedBy);
    List<Product> findByDueDate(LocalDate dueDate);
    List<Product> findByNote(String note);
}
