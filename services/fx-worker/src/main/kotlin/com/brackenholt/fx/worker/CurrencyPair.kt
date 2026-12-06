package com.brackenholt.fx.worker

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class CurrencyPair(
    val id: String,
    val term: Int?,
    val status: String?,
    val feeAmount: BigDecimal?,
    val accountId: String?,
    val currency: String?,
    val effectiveDate: LocalDate?,
    val active: Boolean?,
    val createdAt: Instant?,
    val score: Int?,
    val riskBand: String?,
    val productCode: String?,
    val expiryDate: LocalDate?,
    val updatedAt: Instant?,
    val priority: Int?,
    val reasonCode: String?,
    val externalId: String?,
    val attempts: Int?,
    val channel: String?,
    val note: String?,
    val approvedBy: String?,
)
