package com.brackenholt.fx.worker

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class FxQuote(
    val id: String,
    val approvedBy: String?,
    val amount: BigDecimal?,
    val ratePercent: BigDecimal?,
    val createdAt: Instant?,
    val region: String?,
    val feeAmount: BigDecimal?,
    val externalId: String?,
    val reasonCode: String?,
    val customerId: String?,
    val riskBand: String?,
    val expiryDate: LocalDate?,
    val status: String?,
    val note: String?,
    val limitAmount: BigDecimal?,
    val attempts: Int?,
    val reference: String?,
    val effectiveDate: LocalDate?,
    val updatedAt: Instant?,
    val active: Boolean?,
    val priority: Int?,
)
