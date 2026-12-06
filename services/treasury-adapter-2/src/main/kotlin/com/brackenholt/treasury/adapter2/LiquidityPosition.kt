package com.brackenholt.treasury.adapter2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class LiquidityPosition(
    val id: String,
    val accountId: String?,
    val note: String?,
    val externalId: String?,
    val dueDate: LocalDate?,
    val expiryDate: LocalDate?,
    val priority: Int?,
    val ratePercent: BigDecimal?,
    val riskBand: String?,
    val currency: String?,
    val updatedAt: Instant?,
    val channel: String?,
    val active: Boolean?,
    val effectiveDate: LocalDate?,
    val branchCode: String?,
    val amount: BigDecimal?,
    val feeAmount: BigDecimal?,
    val createdAt: Instant?,
    val term: Int?,
    val score: Int?,
    val region: String?,
)
