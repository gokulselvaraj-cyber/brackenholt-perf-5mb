package com.brackenholt.cards.admin.repository;

import com.brackenholt.cards.admin.domain.CardLimit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardLimitRepository {

    Optional<CardLimit> findById(String id);

    CardLimit save(CardLimit value);

    List<CardLimit> findByApprovedBy(String approvedBy);
    List<CardLimit> findByStatus(String status);
    List<CardLimit> findByBranchCode(String branchCode);
    List<CardLimit> findByChannel(String channel);
    List<CardLimit> findByCustomerId(String customerId);
    List<CardLimit> findByAccountId(String accountId);
    List<CardLimit> findByReference(String reference);
    List<CardLimit> findByDueDate(LocalDate dueDate);
    List<CardLimit> findByExternalId(String externalId);
    List<CardLimit> findByNote(String note);
    List<CardLimit> findByProductCode(String productCode);
}
