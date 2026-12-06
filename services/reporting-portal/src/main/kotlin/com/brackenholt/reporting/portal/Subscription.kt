package com.brackenholt.reporting.portal

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Subscription(
    val id: String,
    val accountId: String?,
    val updatedAt: Instant?,
    val status: String?,
    val term: Int?,
    val expiryDate: LocalDate?,
    val reasonCode: String?,
    val riskBand: String?,
    val limitAmount: BigDecimal?,
    val productCode: String?,
    val amount: BigDecimal?,
    val branchCode: String?,
    val externalId: String?,
    val customerId: String?,
    val attempts: Int?,
    val dueDate: LocalDate?,
    val region: String?,
    val feeAmount: BigDecimal?,
    val active: Boolean?,
    val score: Int?,
    val priority: Int?,
)
