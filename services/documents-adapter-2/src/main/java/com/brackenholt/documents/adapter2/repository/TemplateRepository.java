package com.brackenholt.documents.adapter2.repository;

import com.brackenholt.documents.adapter2.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByRegion(String region);
    List<Template> findByExpiryDate(LocalDate expiryDate);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByCurrency(String currency);
    List<Template> findByChannel(String channel);
    List<Template> findByAccountId(String accountId);
    List<Template> findByReference(String reference);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByCustomerId(String customerId);
    List<Template> findByProductCode(String productCode);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByExternalId(String externalId);
}
