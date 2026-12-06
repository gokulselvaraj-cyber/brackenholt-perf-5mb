package com.brackenholt.treasury.events

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class LiquidityPosition(
    val id: String,
    val updatedAt: Instant?,
    val productCode: String?,
    val currency: String?,
    val note: String?,
    val term: Int?,
    val priority: Int?,
    val branchCode: String?,
    val riskBand: String?,
    val status: String?,
    val channel: String?,
    val reference: String?,
    val score: Int?,
    val ratePercent: BigDecimal?,
    val effectiveDate: LocalDate?,
    val approvedBy: String?,
    val amount: BigDecimal?,
    val createdAt: Instant?,
    val attempts: Int?,
    val active: Boolean?,
    val customerId: String?,
)
