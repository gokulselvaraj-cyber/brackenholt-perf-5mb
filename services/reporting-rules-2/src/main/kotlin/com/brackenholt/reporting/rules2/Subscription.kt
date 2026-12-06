package com.brackenholt.reporting.rules2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Subscription(
    val id: String,
    val createdAt: Instant?,
    val region: String?,
    val attempts: Int?,
    val approvedBy: String?,
    val ratePercent: BigDecimal?,
    val dueDate: LocalDate?,
    val expiryDate: LocalDate?,
    val updatedAt: Instant?,
    val channel: String?,
    val term: Int?,
    val productCode: String?,
    val limitAmount: BigDecimal?,
    val riskBand: String?,
    val feeAmount: BigDecimal?,
    val active: Boolean?,
    val customerId: String?,
    val accountId: String?,
    val currency: String?,
    val externalId: String?,
    val note: String?,
)
