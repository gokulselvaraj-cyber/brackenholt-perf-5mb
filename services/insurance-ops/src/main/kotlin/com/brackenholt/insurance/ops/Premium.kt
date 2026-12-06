package com.brackenholt.insurance.ops

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Premium(
    val id: String,
    val priority: Int?,
    val accountId: String?,
    val expiryDate: LocalDate?,
    val dueDate: LocalDate?,
    val limitAmount: BigDecimal?,
    val status: String?,
    val ratePercent: BigDecimal?,
    val branchCode: String?,
    val productCode: String?,
    val reference: String?,
    val approvedBy: String?,
    val externalId: String?,
    val term: Int?,
    val riskBand: String?,
    val reasonCode: String?,
    val createdAt: Instant?,
    val customerId: String?,
    val attempts: Int?,
    val score: Int?,
    val feeAmount: BigDecimal?,
)
