package com.brackenholt.mortgages.gateway2.repository;

import com.brackenholt.mortgages.gateway2.domain.Product;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    Product save(Product value);

    List<Product> findByAccountId(String accountId);
    List<Product> findByCurrency(String currency);
    List<Product> findByNote(String note);
    List<Product> findByRegion(String region);
    List<Product> findByChannel(String channel);
    List<Product> findByApprovedBy(String approvedBy);
    List<Product> findByExpiryDate(LocalDate expiryDate);
    List<Product> findByDueDate(LocalDate dueDate);
    List<Product> findByStatus(String status);
    List<Product> findByCustomerId(String customerId);
    List<Product> findByRiskBand(String riskBand);
    List<Product> findByReference(String reference);
}
