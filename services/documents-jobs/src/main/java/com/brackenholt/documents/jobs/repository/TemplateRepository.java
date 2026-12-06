package com.brackenholt.documents.jobs.repository;

import com.brackenholt.documents.jobs.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByReference(String reference);
    List<Template> findByCustomerId(String customerId);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByReasonCode(String reasonCode);
    List<Template> findByApprovedBy(String approvedBy);
    List<Template> findByExternalId(String externalId);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByProductCode(String productCode);
    List<Template> findByCurrency(String currency);
    List<Template> findByExpiryDate(LocalDate expiryDate);
}
