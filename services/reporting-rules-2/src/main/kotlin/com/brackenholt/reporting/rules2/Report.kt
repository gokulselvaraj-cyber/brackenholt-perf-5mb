package com.brackenholt.reporting.rules2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Report(
    val id: String,
    val status: String?,
    val channel: String?,
    val expiryDate: LocalDate?,
    val note: String?,
    val active: Boolean?,
    val createdAt: Instant?,
    val currency: String?,
    val attempts: Int?,
    val productCode: String?,
    val limitAmount: BigDecimal?,
    val feeAmount: BigDecimal?,
    val updatedAt: Instant?,
    val reasonCode: String?,
    val customerId: String?,
    val ratePercent: BigDecimal?,
    val approvedBy: String?,
    val amount: BigDecimal?,
    val priority: Int?,
    val reference: String?,
    val term: Int?,
)
