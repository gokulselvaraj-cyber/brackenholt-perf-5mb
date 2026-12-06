package com.brackenholt.mortgages.adapter2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class MortgageCase(
    val id: String,
    val productCode: String?,
    val customerId: String?,
    val riskBand: String?,
    val attempts: Int?,
    val active: Boolean?,
    val amount: BigDecimal?,
    val createdAt: Instant?,
    val ratePercent: BigDecimal?,
    val region: String?,
    val priority: Int?,
    val feeAmount: BigDecimal?,
    val channel: String?,
    val currency: String?,
    val note: String?,
    val status: String?,
    val dueDate: LocalDate?,
    val score: Int?,
    val updatedAt: Instant?,
    val branchCode: String?,
    val reasonCode: String?,
)
