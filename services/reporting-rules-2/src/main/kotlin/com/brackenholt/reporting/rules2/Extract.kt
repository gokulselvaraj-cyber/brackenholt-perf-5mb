package com.brackenholt.reporting.rules2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Extract(
    val id: String,
    val dueDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val active: Boolean?,
    val createdAt: Instant?,
    val term: Int?,
    val riskBand: String?,
    val priority: Int?,
    val reference: String?,
    val externalId: String?,
    val branchCode: String?,
    val score: Int?,
    val amount: BigDecimal?,
    val feeAmount: BigDecimal?,
    val expiryDate: LocalDate?,
    val channel: String?,
    val approvedBy: String?,
    val attempts: Int?,
    val limitAmount: BigDecimal?,
    val productCode: String?,
    val status: String?,
)
