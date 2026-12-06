package com.brackenholt.reconciliation.gateway

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Adjustment(
    val id: String,
    val currency: String?,
    val channel: String?,
    val approvedBy: String?,
    val externalId: String?,
    val reasonCode: String?,
    val updatedAt: Instant?,
    val accountId: String?,
    val term: Int?,
    val effectiveDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val active: Boolean?,
    val dueDate: LocalDate?,
    val expiryDate: LocalDate?,
    val priority: Int?,
    val ratePercent: BigDecimal?,
    val riskBand: String?,
    val attempts: Int?,
    val status: String?,
    val createdAt: Instant?,
    val reference: String?,
)
