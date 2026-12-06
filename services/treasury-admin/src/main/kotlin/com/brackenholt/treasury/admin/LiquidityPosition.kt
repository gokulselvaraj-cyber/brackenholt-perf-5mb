package com.brackenholt.treasury.admin

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class LiquidityPosition(
    val id: String,
    val createdAt: Instant?,
    val ratePercent: BigDecimal?,
    val productCode: String?,
    val dueDate: LocalDate?,
    val attempts: Int?,
    val note: String?,
    val externalId: String?,
    val riskBand: String?,
    val priority: Int?,
    val status: String?,
    val reference: String?,
    val currency: String?,
    val accountId: String?,
    val effectiveDate: LocalDate?,
    val approvedBy: String?,
    val score: Int?,
    val region: String?,
    val limitAmount: BigDecimal?,
    val channel: String?,
    val updatedAt: Instant?,
)
