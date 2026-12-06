package com.brackenholt.treasury.events

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class CashForecast(
    val id: String,
    val channel: String?,
    val productCode: String?,
    val term: Int?,
    val note: String?,
    val riskBand: String?,
    val branchCode: String?,
    val updatedAt: Instant?,
    val feeAmount: BigDecimal?,
    val ratePercent: BigDecimal?,
    val approvedBy: String?,
    val expiryDate: LocalDate?,
    val accountId: String?,
    val dueDate: LocalDate?,
    val customerId: String?,
    val status: String?,
    val attempts: Int?,
    val region: String?,
    val limitAmount: BigDecimal?,
    val score: Int?,
    val reasonCode: String?,
)
