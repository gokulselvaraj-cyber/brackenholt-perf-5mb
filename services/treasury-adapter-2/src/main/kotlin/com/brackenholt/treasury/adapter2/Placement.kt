package com.brackenholt.treasury.adapter2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Placement(
    val id: String,
    val updatedAt: Instant?,
    val score: Int?,
    val ratePercent: BigDecimal?,
    val accountId: String?,
    val expiryDate: LocalDate?,
    val attempts: Int?,
    val feeAmount: BigDecimal?,
    val customerId: String?,
    val externalId: String?,
    val approvedBy: String?,
    val branchCode: String?,
    val note: String?,
    val productCode: String?,
    val limitAmount: BigDecimal?,
    val amount: BigDecimal?,
    val dueDate: LocalDate?,
    val currency: String?,
    val effectiveDate: LocalDate?,
    val reasonCode: String?,
    val term: Int?,
)
